package com.pag.entitlement.services;

import com.pag.entitlement.models.entities.GpfRecord;
import com.pag.entitlement.repositories.GpfLedgerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GpfService {

    private final GpfLedgerRepository repository;

    public GpfService(GpfLedgerRepository repository) {
        this.repository = repository;
    }

    public GpfRecord addRecord(GpfRecord record) {
        return repository.save(record);
    }

    public List<GpfRecord> getAllRecords() {
        return repository.findAll();
    }

    public List<GpfRecord> getByGpfNumber(String gpfNumber) {
        return repository.findByGpfNumber(gpfNumber);
    }

    public Optional<GpfRecord> getById(Long id) {
        return repository.findById(id);
    }

    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }
        public GpfRecord updateRecord(Long id, GpfRecord updated) {
        GpfRecord existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("GPF record not found with id: " + id));
        existing.setGpfNumber(updated.getGpfNumber());
        existing.setEmployeeName(updated.getEmployeeName());
        existing.setTransactionType(updated.getTransactionType());
        existing.setAmount(updated.getAmount());
        existing.setClosingBalance(updated.getClosingBalance());
        existing.setTransactionDate(updated.getTransactionDate());
        return repository.save(existing);
    }

}
