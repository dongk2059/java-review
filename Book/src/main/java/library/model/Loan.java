package library.model;

import java.time.LocalDate;

public class Loan {
    private static int nextId = 1;
    private final int id;
    private final Book book;
    private final Member member;
    private final LocalDate borrowDate;
    private final  LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus status;

    public Loan( Book book, Member member, LocalDate borrowDate) {
        if(book == null){
            throw new IllegalArgumentException("Book không được null");
        }

        if(member == null){
            throw new IllegalArgumentException("Member không thể null");
        }

        if(borrowDate == null){
            throw new IllegalArgumentException("Ngày mượn không thể bằng null");
        }

        this.id = nextId++;

        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        dueDate = borrowDate.plusDays(member.getLoanDays());
        returnDate = null;
        status = LoanStatus.BORROWING;

    }

    public Loan(Book book, Member member) {
        this(book, member, LocalDate.now());
    }
    public void markReturned(){

        if(status == LoanStatus.RETURNED){
            throw new IllegalStateException("Phiếu #" + id + "Đã được trả rồi");

        }
        returnDate = LocalDate.now();
        status = LoanStatus.RETURNED;

    }

    public boolean isOverdue(){
        return status == LoanStatus.BORROWING && LocalDate.now().isAfter(dueDate);

    }



    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", book=" + book +
                ", member=" + member +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", status=" + status +
                '}';
    }
}
