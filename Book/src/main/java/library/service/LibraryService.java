package library.service;

import library.exception.BookNotAvailableException;
import library.exception.LoanLimitExceededException;
import library.model.Book;
import library.model.Category;
import library.model.Loan;
import library.model.LoanStatus;
import library.model.Member;
import library.repository.BookRepository;
import library.repository.LoanRepository;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LibraryService {
    private final BookRepository books;
    private final LoanRepository loans;

    public LibraryService(BookRepository books, LoanRepository loans) {
        this.books = books;
        this.loans = loans;
    }

    public Loan borrowBook(String isbn, Member member) {

        Book book = books.findByIsbn(isbn);


        if (book.getAvailableCopies() <= 0) {
            throw new BookNotAvailableException("sách " + book.getTitle() + " đã hết");
        }

        long dangMuon = loans.findByMember(member).stream()
                .filter(l -> l.getStatus() == LoanStatus.BORROWING)
                .count();
        if (dangMuon >= member.getMaxBooks()) {
            throw new LoanLimitExceededException(member.getName() + " đã mượn " + dangMuon + "/" + member.getMaxBooks() + " cuốn, phải trả bớt trước");

        }


        book.decreaseCopy();
        Loan loan = new Loan(book, member);
        loans.save(loan);
        return loan;
    }
    private static final long PHAT_MOI_NGAY = 5000;
    public long returnBook(int loanId) {
        // TODO 1: tìm phiếu theo loanId
        Loan loan = loans.findById(loanId);

        // TODO 2: đánh dấu phiếu đã trả
        loan.markReturned();


        // TODO 3: đưa sách lên lại kệ (sách nằm trong phiếu: loan.get____())
        loan.getBook().increaseCopy();


        // TODO 4: tính phạt
        long treNgay = ChronoUnit.DAYS.between(loan.getDueDate(), loan.getReturnDate());
        if (treNgay <= 0) {
            return 0;
        }
        return treNgay * PHAT_MOI_NGAY;
    }
    public Map<Category, Long> demSachTheoTheLoai() {
        return books.findAll().stream()
                .collect(Collectors.groupingBy(Book::getCategory, Collectors.counting()));
    }
    public List<Loan> phieuQuaHan() {
        return loans.findAll().stream()     // ① lấy tất cả phiếu mượn
                .filter(Loan::isOverdue)            // ② chỉ giữ phiếu đang mượn và đã quá hạn
                .toList();
    }
    public List<Map.Entry<String, Long>> topNguoiMuon(int n) {
        return loans.findAll().stream()
                .collect(Collectors.groupingBy(l -> l.getMember().getName(), Collectors.counting()))  // ① Map<tên, số phiếu>
                .entrySet().stream()                                              // ② Map → stream các cặp
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))       // ③ giảm dần theo số phiếu
                .limit(n)                                                         // ④ lấy n người đầu
                .toList();
    }
}








