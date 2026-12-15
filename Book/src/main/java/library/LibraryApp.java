package library;

import library.console.LibraryConsole;
import library.model.Book;
import library.model.Category;
import library.model.Loan;
import library.model.Member;
import library.model.Student;
import library.model.Teacher;
import library.repository.BookRepository;
import library.repository.InMemoryBookRepository;
import library.repository.InMemoryLoanRepository;
import library.repository.LoanRepository;
import library.service.LibraryService;

import java.time.LocalDate;
import java.util.List;

public class LibraryApp {
    public static void main(String[] args) {
        // 1. Lắp ráp các tầng: repository → service
        BookRepository books = new InMemoryBookRepository();
        LoanRepository loans = new InMemoryLoanRepository();
        LibraryService service = new LibraryService(books, loans);

        // 2. Dữ liệu mẫu
        books.save(new Book("978-01", "Clean Code", "Robert Martin", Category.PROGRAMMING, 2));
        books.save(new Book("978-02", "Vũ trụ", "Carl Sagan", Category.SCIENCE, 1));
        books.save(new Book("978-03", "Dế Mèn", "Tô Hoài", Category.NOVEL, 5));

        Member an = new Student("An", null);                 // tối đa 3 cuốn, 14 ngày
        Member minh = new Teacher("Minh", "0901234567");     // 30 ngày
        List<Member> members = List.of(an, minh);

        // Phiếu cũ của Minh: mượn 1/11, hạn 1/12 → trả bây giờ sẽ bị phạt (để test chức năng 4)
        Book cleanCode = books.findByIsbn("978-01");
        cleanCode.decreaseCopy();
        loans.save(new Loan(cleanCode, minh, LocalDate.of(2026, 11, 1)));

        // 3. Chạy menu
        new LibraryConsole(service, books, members).run();
    }
}
