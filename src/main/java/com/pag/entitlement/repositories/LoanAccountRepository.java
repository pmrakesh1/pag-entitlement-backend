package com.pag.entitlement.repositories;

import com.pag.entitlement.models.entities.LoanDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanAccountRepository extends JpaRepository<LoanDetail, Long> {
    Optional<LoanDetail> findByLoanAccountNo(String loanAccountNo);
}
