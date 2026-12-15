package library.repository;

import library.model.Book;

import java.util.List;

public interface BookRepository {
    void save(Book b);
    Book findByIsbn(String isbn);
    List<Book> findAll();


}
