package library.model;

import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private  String author;
    private final Category category;
    private int totalCopies;
    private int availableCopies;

    public Book(String isbn, String title, String author, Category category, int totalCopies) {

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN không được để trống");
        }
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Tiêu đề không được để trống");
        }
        if(author == null || author.isBlank()) {
            throw new IllegalArgumentException("Tác giả không được để trống");
        }
        if(category == null) {
            throw new IllegalArgumentException("Thể loại không được để trống");
        }
        if(totalCopies < 1) {
            throw new IllegalArgumentException("Số lượng bản sao phải lớn hơn 0");
        }
        this.isbn = isbn;
        this.title = title;
        this.category = category;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public Category getCategory() {
        return category;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void decreaseCopy(){
        if(availableCopies <= 0) {
            throw new IllegalStateException("Không còn bản sao nào có sẵn để mượn");
        }
        availableCopies--;
    }
    public void increaseCopy(){
        if(availableCopies >= totalCopies) {
            throw new IllegalStateException("Số lượng bản sao có sẵn không thể vượt quá tổng số bản sao");
        }
        availableCopies++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)  %d/%d", isbn, title, author, category.getLabel(), availableCopies, totalCopies);
    }
}
