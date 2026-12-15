package library.repository;

import library.exception.NotFoundException;
import library.model.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBookRepository implements BookRepository{
    private final Map<String, Book> data = new HashMap<>();
    @Override
    public void save(Book b) {
        data.put(b.getIsbn(),b);

    }

    @Override
    public Book findByIsbn(String isbn) {
        if (!data.containsKey(isbn)){
            throw new NotFoundException("Không tìm thấy phiếu mượn #" + isbn);
        }
        return data.get(isbn);
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(data.values());
    }
}
