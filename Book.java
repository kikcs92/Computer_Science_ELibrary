public class Book {
    private String title;
    private String author;
    private String category;
    private boolean available;
    private String reservedBy;

    public Book(String title, String author) {
        this(title, author, "General CS", true, "");
    }

    public Book(String title, String author, String category) {
        this(title, author, category, true, "");
    }

    public Book(String title, String author, String category, boolean available) {
        this(title, author, category, available, "");
    }

    public Book(String title, String author, String category, boolean available, String reservedBy) {
        this.title = title;
        this.author = author;
        this.category = (category == null || category.trim().isEmpty()) ? "General CS" : category.trim();
        this.available = available;
        this.reservedBy = (reservedBy == null) ? "" : reservedBy.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = (category == null || category.trim().isEmpty()) ? "General CS" : category.trim();
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(String reservedBy) {
        this.reservedBy = (reservedBy == null) ? "" : reservedBy.trim();
    }

    public boolean hasReservation() {
        return reservedBy != null && !reservedBy.trim().isEmpty();
    }

    public String toRecord() {
        return escape(title) + "|"
                + escape(author) + "|"
                + escape(category) + "|"
                + available + "|"
                + escape(reservedBy);
    }

    public static Book fromRecord(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 3) {
            return null;
        }
        String t = unescape(parts[0]).trim();
        String a = unescape(parts[1]).trim();
        if (t.isEmpty() || a.isEmpty()) {
            return null;
        }
        if (parts.length >= 4) {
            String cat = unescape(parts[2]).trim();
            if (cat.isEmpty()) {
                cat = "General CS";
            }
            boolean avail = Boolean.parseBoolean(parts[3].trim());
            String resBy = (parts.length >= 5) ? unescape(parts[4]).trim() : "";
            return new Book(t, a, cat, avail, resBy);
        } else {
            boolean avail = Boolean.parseBoolean(parts[2].trim());
            return new Book(t, a, "General CS", avail, "");
        }
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("|", "\\p");
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\p", "|").replace("\\\\", "\\");
    }

    @Override
    public String toString() {
        return title + " - " + author + " [" + category + "]" + (available ? " (Available)" : " (Borrowed)");
    }
}