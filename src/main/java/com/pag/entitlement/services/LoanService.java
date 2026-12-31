package com.pag.entitlement.services;

import com.pag.entitlement.models.entities.LoanDetail;
import com.pag.entitlement.repositories.LoanAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    private final LoanAccountRepository repository;

    public LoanService(LoanAccountRepository repository) {
        this.repository = repository;
    }

    public LoanDetail createLoan(LoanDetail loan) {
        return repository.save(loan);
    }

    public List<LoanDetail> getAllLoans() {
        return repository.findAll();
    }

    public Optional<LoanDetail> getByAccountNo(String accountNo) {
        return repository.findByLoanAccountNo(accountNo);
    }

    public LoanDetail updateStatus(Long id, String newStatus) {
        LoanDetail existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));
        existing.setStatus(newStatus.toUpperCase());
        return repository.save(existing);
    }

    public void deleteLoan(Long id) {
        repository.deleteById(id);
    }

        public LoanDetail updateLoan(Long id, LoanDetail updated) {
        LoanDetail existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));
        existing.setLoanAccountNo(updated.getLoanAccountNo());
        existing.setEmployeeName(updated.getEmployeeName());
        existing.setLoanType(updated.getLoanType());
        existing.setSanctionedAmount(updated.getSanctionedAmount());
        existing.setOutstandingAmount(updated.getOutstandingAmount());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus().toUpperCase());
        }
        return repository.save(existing);
    }

}
