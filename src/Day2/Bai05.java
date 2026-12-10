package Day2;

import java.time.Year;

public class Bai05 {
    public static void main(String[] args) {
        Book b = new Book("978-1", "Clean Code", "Robert Martin", 2008);
        System.out.println(b);

        b.borrow();
        System.out.println(b);

        test(() -> b.borrow());          // mượn lần 2 → lỗi
        b.returnBook();
        System.out.println(b);
        test(() -> b.returnBook());      // trả khi chưa mượn → lỗi

        System.out.println("--- Test dữ liệu sai ---");
        test(() -> new Book("978-2", "X", "Y", 1200));
        test(() -> new Book("978-3", "X", "Y", 2099));
        test(() -> new Book("", "X", "Y", 2000));
        test(() -> new Book("978-4", "  ", "Y", 2000));
    }

    static void test(Runnable action) {
        try {
            action.run();
            System.out.println("❌ Không báo lỗi!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("✅ " + e.getMessage());
        }
    }
}

class Book {
    public static final int MIN_YEAR = 1450;   // hằng số: dùng chung, không đổi

    private final String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;                 // trạng thái

    public Book(String isbn, String title, String author, int year) {
        if (isbn == null || isbn.isBlank())
            throw new IllegalArgumentException("ISBN không được rỗng");
        this.isbn = isbn;
        setTitle(title);
        setAuthor(author);
        setYear(year);
        this.available = true;                 // sách mới luôn ở trên kệ
    }

    public void borrow() {
        if (!available)
            throw new IllegalStateException("Sách đang được mượn, không thể mượn tiếp");
        available = false;
    }

    public void returnBook() {
        if (available)
            throw new IllegalStateException("Sách chưa được mượn, không thể trả");
        available = true;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Tên sách không được rỗng");
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank())
            throw new IllegalArgumentException("Tác giả không được rỗng");
        this.author = author.trim();
    }

    public void setYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < MIN_YEAR || year > currentYear)
            throw new IllegalArgumentException(
                    "Năm xuất bản phải từ " + MIN_YEAR + " đến " + currentYear);
        this.year = year;
    }

    public String getIsbn()       { return isbn; }
    public String getTitle()      { return title; }
    public String getAuthor()     { return author; }
    public int getYear()          { return year; }
    public boolean isAvailable()  { return available; }   // getter boolean đặt tên isXxx
    // KHÔNG có setAvailable: trạng thái chỉ đổi qua borrow/returnBook

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%d) · %s",
                isbn, title, author, year, available ? "Còn sách" : "Đang được mượn");
    }
}