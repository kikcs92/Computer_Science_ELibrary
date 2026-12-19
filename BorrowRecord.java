import java.time.LocalDate;

public class BorrowRecord {
    private String studentName;
    private String bookTitle;
    private String borrowDate;
    private String dueDate;
    private String returnDate; // "ACTIVE" if still borrowed
    private int rating;       // 0 if not rated yet, 1..5 otherwise
    private String review;      // short note or "-"

    public BorrowRecord(String studentName, String bookTitle, String borrowDate,
                        String dueDate, String returnDate, int rating, String review) {
        this.studentName = studentName;
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = (returnDate == null || returnDate.trim().isEmpty()) ? "ACTIVE" : returnDate.trim();
        this.rating = Math.max(0, Math.min(5, rating));
        this.review = (review == null || review.trim().isEmpty()) ? "-" : review.trim();
    }

    public String getStudentName() {
        return studentName;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = Math.max(0, Math.min(5, rating));
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = (review == null || review.trim().isEmpty()) ? "-" : review.trim();
    }

    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(returnDate);
    }

    public boolean isOverdue() {
        if (!isActive()) {
            return false;
        }
        try {
            LocalDate due = LocalDate.parse(dueDate);
            return LocalDate.now().isAfter(due);
        } catch (Exception e) {
            return false;
        }
    }

    public String toRecord() {
        return escape(studentName) + "|"
                + escape(bookTitle) + "|"
                + escape(borrowDate) + "|"
                + escape(dueDate) + "|"
                + escape(returnDate) + "|"
                + rating + "|"
                + escape(review);
    }

    public static BorrowRecord fromRecord(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 5) {
            return null;
        }
        String student = unescape(parts[0]).trim();
        String title = unescape(parts[1]).trim();
        String bDate = unescape(parts[2]).trim();
        String dDate = unescape(parts[3]).trim();
        String rDate = unescape(parts[4]).trim();
        int rate = 0;
        if (parts.length >= 6) {
            try {
                rate = Integer.parseInt(parts[5].trim());
            } catch (NumberFormatException ignored) {
                rate = 0;
            }
        }
        String rev = (parts.length >= 7) ? unescape(parts[6]).trim() : "-";
        if (student.isEmpty() || title.isEmpty()) {
            return null;
        }
        return new BorrowRecord(student, title, bDate, dDate, rDate, rate, rev);
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("|", "\\p");
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\p", "|").replace("\\\\", "\\");
    }
}