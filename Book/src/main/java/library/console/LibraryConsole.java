package library.console;

import library.exception.NotFoundException;
import library.model.Book;
import library.model.Category;
import library.model.Loan;
import library.model.Member;
import library.repository.BookRepository;
import library.service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class LibraryConsole {
    private final LibraryService service;
    private final BookRepository books;
    private final List<Member> members;
    private final Scanner sc = new Scanner(System.in);

    public LibraryConsole(LibraryService service, BookRepository books, List<Member> members) {
        this.service = service;
        this.books = books;
        this.members = members;
    }

    public void run() {
        while (true) {
            System.out.println("\n=== THƯ VIỆN ===");
            System.out.println("1. Thêm sách   2. Xem sách   3. Mượn   4. Trả   5. Thống kê   0. Thoát");
            System.out.print("Chọn: ");
            String chon = sc.nextLine();
            try {
                switch (chon) {
                    case "1" -> themSach();
                    case "2" -> books.findAll().forEach(System.out::println);
                    case "3" -> muonSach();
                    case "4" -> traSach();
                    case "5" -> {
                        System.out.println("Số đầu sách theo thể loại: " + service.demSachTheoTheLoai());
                        System.out.println("Phiếu quá hạn:");
                        service.phieuQuaHan().forEach(System.out::println);
                        System.out.println("Top người mượn: " + service.topNguoiMuon(3));
                    }
                    case "0" -> { System.out.println("Tạm biệt!"); return; }
                    default -> System.out.println("Chỉ chọn 0–5");
                }
            } catch (RuntimeException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private void themSach() {
        System.out.print("ISBN: ");      String isbn = sc.nextLine();
        System.out.print("Tên sách: ");  String title = sc.nextLine();
        System.out.print("Tác giả: ");   String author = sc.nextLine();
        System.out.print("Thể loại (1 Lập trình, 2 Khoa học, 3 Tiểu thuyết): ");
        Category cat = Category.values()[Integer.parseInt(sc.nextLine()) - 1];
        System.out.print("Số bản: ");    int copies = Integer.parseInt(sc.nextLine());
        books.save(new Book(isbn, title, author, cat, copies));
        System.out.println("✅ Đã thêm");
    }

    private Member timMember(int id) {
        return members.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Không có bạn đọc #" + id));
    }

    private void muonSach() {
        // A: in danh sách bạn đọc
        for (Member member : members) {
            System.out.println(member);
        }

        // B: hỏi id bạn đọc rồi tìm Member
        System.out.print("Id bạn đọc: ");
        int memberId = Integer.parseInt(sc.nextLine());
        Member m = timMember(memberId);

        // C: hỏi ISBN
        System.out.print("ISBN: ");
        String isbn = sc.nextLine();

        // D: giao việc cho Service, in kết quả
        Loan loan = service.borrowBook(isbn, m);
        System.out.println("✅ Mượn thành công: " + loan);
    }

    private void traSach() {
        // E: hỏi id phiếu mượn
        System.out.print("Id phiếu: ");
        int loanId = Integer.parseInt(sc.nextLine());

        // F: giao việc cho Service
        long phat = service.returnBook(loanId);

        // G: báo kết quả
        if (phat == 0) {
            System.out.println("✅ Trả sách thành công");
        } else {
            System.out.println("⚠️ Trả trễ, phạt " + phat + "đ");
        }
    }
}
