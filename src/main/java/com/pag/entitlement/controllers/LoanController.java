package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.LoanDetail;
import com.pag.entitlement.services.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Loans & advances */
@RestController
@RequestMapping("/api/loan")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping("/ping")
    public String ping() {
        return "LoanController is up";
    }

    @PostMapping
    public ResponseEntity<LoanDetail> createLoan(@RequestBody LoanDetail loan) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.createLoan(loan));
    }

    @GetMapping
    public ResponseEntity<List<LoanDetail>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @GetMapping("/account/{accountNo}")
    public ResponseEntity<LoanDetail> getByAccountNo(@PathVariable String accountNo) {
        return loanService.getByAccountNo(accountNo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<LoanDetail> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(loanService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return ResponseEntity.noContent().build();
    }

        @PutMapping("/{id}")
    public ResponseEntity<LoanDetail> updateLoan(@PathVariable Long id, @RequestBody LoanDetail loan) {
        return ResponseEntity.ok(loanService.updateLoan(id, loan));
    }

}
