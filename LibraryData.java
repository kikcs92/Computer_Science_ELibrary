import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LibraryData {
    private static final String FILE_NAME = "books_data.txt";
    private static final String RECORDS_FILE = "borrow_records.txt";
    private static final String REPORT_FILE = "library_report.txt";

    public static ArrayList<Book> books = new ArrayList<>();
    public static ArrayList<BorrowRecord> borrowRecords = new ArrayList<>();

    public static final String[] CATEGORIES = {
        "All Categories",
        "General CS",
        "Programming",
        "Data Structures",
        "HCI",
        "Databases",
        "Software Engineering",
        "AI",
        "Networks"
    };

    public static final String[] BOOK_CATEGORIES = {
        "General CS",
        "Programming",
        "Data Structures",
        "HCI",
        "Databases",
        "Software Engineering",
        "AI",
        "Networks"
    };

    static {
        loadFromFile();
        if (books.isEmpty()) {
            books.add(new Book("Java Programming", "John Smith", "Programming"));
            books.add(new Book("Data Structures", "Ali Hassan", "Data Structures"));
            books.add(new Book("Human-Computer Interaction", "Sara Ahmed", "HCI"));
            books.add(new Book("Database Systems", "Omar Khalid", "Databases"));
            books.add(new Book("Software Engineering", "Noor Al-Din", "Software Engineering"));
            books.add(new Book("Computer Networks", "Layla Kareem", "Networks"));
            books.add(new Book("Artificial Intelligence", "Zaid Mansoor", "AI"));
            saveToFile();
        }
        loadRecordsFromFile();
    }

    public static boolean bookExists(String title, String author, Book excludeBook) {
        for (Book b : books) {
            if (b == excludeBook) {
                continue;
            }
            if (b.getTitle().equalsIgnoreCase(title.trim())
                    && b.getAuthor().equalsIgnoreCase(author.trim())) {
                return true;
            }
        }
        return false;
    }

    public static Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title.trim())) {
                return b;
            }
        }
        return null;
    }

    public static void borrowBook(Book book, String studentName, int loanDays) {
        String cleanStudent = (studentName == null || studentName.trim().isEmpty()) ? "Student" : studentName.trim();
        LocalDate today = LocalDate.now();
        LocalDate due = today.plusDays(Math.max(1, loanDays));

        book.setAvailable(false);
        if (cleanStudent.equalsIgnoreCase(book.getReservedBy())) {
            book.setReservedBy("");
        }

        borrowRecords.add(new BorrowRecord(
                cleanStudent,
                book.getTitle(),
                today.toString(),
                due.toString(),
                "ACTIVE",
                0,
                "-"
        ));
        saveToFile();
        saveRecordsToFile();
    }

    public static boolean returnBook(Book book, int rating, String review) {
        if (book.isAvailable()) {
            return false;
        }
        String todayStr = LocalDate.now().toString();
        BorrowRecord targetRecord = null;
        for (int i = borrowRecords.size() - 1; i >= 0; i--) {
            BorrowRecord r = borrowRecords.get(i);
            if (r.getBookTitle().equalsIgnoreCase(book.getTitle()) && r.isActive()) {
                targetRecord = r;
                break;
            }
        }
        if (targetRecord != null) {
            targetRecord.setReturnDate(todayStr);
            if (rating >= 1 && rating <= 5) {
                targetRecord.setRating(rating);
                targetRecord.setReview(review);
            }
        }

        book.setAvailable(true);
        saveToFile();
        saveRecordsToFile();
        return true;
    }

    public static double getAverageRating(String bookTitle) {
        int sum = 0;
        int count = 0;
        for (BorrowRecord r : borrowRecords) {
            if (r.getBookTitle().equalsIgnoreCase(bookTitle) && r.getRating() >= 1 && r.getRating() <= 5) {
                sum += r.getRating();
                count++;
            }
        }
        return (count == 0) ? 0.0 : (double) sum / count;
    }

    public static int getRatingCount(String bookTitle) {
        int count = 0;
        for (BorrowRecord r : borrowRecords) {
            if (r.getBookTitle().equalsIgnoreCase(bookTitle) && r.getRating() >= 1 && r.getRating() <= 5) {
                count++;
            }
        }
        return count;
    }

    public static String exportReport() {
        int total = books.size();
        int available = 0;
        int reserved = 0;
        int activeLoans = 0;
        for (Book b : books) {
            if (b.isAvailable()) available++;
            if (b.hasReservation()) reserved++;
        }
        for (BorrowRecord r : borrowRecords) {
            if (r.isActive()) activeLoans++;
        }
        int borrowed = total - available;
        double occupancy = (total == 0) ? 0.0 : (borrowed * 100.0) / total;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REPORT_FILE))) {
            writer.write("=== Computer Science E-Library Report ===");
            writer.newLine();
            writer.write("Generated Date: " + LocalDate.now());
            writer.newLine();
            writer.write("Total Books: " + total);
            writer.newLine();
            writer.write("Available Books: " + available);
            writer.newLine();
            writer.write("Borrowed Books: " + borrowed);
            writer.newLine();
            writer.write("Reserved Books: " + reserved);
            writer.newLine();
            writer.write("Active Borrow Records: " + activeLoans);
            writer.newLine();
            writer.write(String.format("Occupancy Rate: %.1f%%", occupancy));
            writer.newLine();
            writer.newLine();
            writer.write("--- Books Catalog ---");
            writer.newLine();
            for (Book b : books) {
                double avg = getAverageRating(b.getTitle());
                String ratingStr = (avg > 0) ? String.format("%.1f/5", avg) : "No ratings";
                writer.write(b.getTitle() + " | Author: " + b.getAuthor()
                        + " | Category: " + b.getCategory()
                        + " | Status: " + (b.isAvailable() ? "Available" : "Borrowed")
                        + " | Rating: " + ratingStr
                        + (b.hasReservation() ? " | Reserved by: " + b.getReservedBy() : ""));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return REPORT_FILE;
    }

    public static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book b : books) {
                writer.write(b.toRecord());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadFromFile() {
        books.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Book b = Book.fromRecord(line);
                    if (b != null) {
                        books.add(b);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveRecordsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RECORDS_FILE))) {
            for (BorrowRecord r : borrowRecords) {
                writer.write(r.toRecord());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadRecordsFromFile() {
        borrowRecords.clear();
        File file = new File(RECORDS_FILE);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    BorrowRecord r = BorrowRecord.fromRecord(line);
                    if (r != null) {
                        borrowRecords.add(r);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}