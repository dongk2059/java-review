package library;

import java.util.List;

public interface BookRepository {
    void save(Book b);
    Book findByIsbn(String isbn);
    List<Book> findAll();


}
