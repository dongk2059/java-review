package library.repository;

import library.model.Loan;
import library.model.Member;

import java.util.List;

public interface LoanRepository {
    void save(Loan l);
    Loan findById(int id);               // không có → NotFoundException
    List<Loan> findAll();
    List<Loan> findByMember(Member m);

}
