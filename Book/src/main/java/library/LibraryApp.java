package library;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

public class LibraryApp {
    public static void main(String[] args) {
        BookRepository books = new InMemoryBookRepository();
        LoanRepository loans = new InMemoryLoanRepository();

        Member lan = new Student("Lan", null);
        Book b1 = new Book("978-01", "Clean Code", "Robert Martin", Category.PROGRAMMING, 2);
        Book b2 = new Book("978-02", "Vũ trụ", "Carl Sagan", Category.SCIENCE, 1);
        books.save(b1);
        books.save(b2);

        loans.save(new Loan(b1, lan));
        loans.save(new Loan(b2, lan));

        books.findAll().forEach(System.out::println);           // (1)
        System.out.println(loans.findByMember(lan).size());     // (2)
        System.out.println(books.findByIsbn("978-02").getTitle()); // (3)
        books.findByIsbn("999");                                // (4)                    // (5) ?
    }
}
