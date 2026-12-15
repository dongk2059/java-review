package library.repository;

import library.exception.NotFoundException;
import library.model.Loan;
import library.model.Member;

import java.util.*;

public class InMemoryLoanRepository implements LoanRepository {
    private final Map<Integer, Loan> data = new HashMap<>();   // key = id phiếu

    @Override
    public void save(Loan l) {
        data.put(l.getId(), l);
    }

    @Override
    public Loan findById(int id) {
        if (!data.containsKey(id)){
            throw new NotFoundException("Không tìm thấy phiếu mượn #"+id);

        }
        return data.get(id);
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public List<Loan> findByMember(Member m) {
        return data.values().stream()
                .filter(l -> l.getMember().getId() == m.getId())   // ② phiếu nào thuộc về m?
                .toList();
    }
}