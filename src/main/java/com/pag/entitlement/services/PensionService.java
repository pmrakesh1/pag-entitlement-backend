package com.pag.entitlement.services;

import com.pag.entitlement.models.entities.PensionCase;
import com.pag.entitlement.repositories.PensionCaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PensionService {

    private static final Logger log = LoggerFactory.getLogger(PensionService.class);
    private final PensionCaseRepository repository;

    public PensionService(PensionCaseRepository repository) {
        this.repository = repository;
    }

    public void initialize() {
        log.info("Initializing PensionService");
        System.out.println("[PensionService] Service active and listening.");
    }

    public PensionCase createCase(PensionCase pensionCase) {
        log.info("Creating pension case for employee: {}", pensionCase.getEmployeeName());
        return repository.save(pensionCase);
    }

    public List<PensionCase> getAllCases() {
        return repository.findAll();
    }

    public Optional<PensionCase> getCaseById(Long id) {
        return repository.findById(id);
    }

    public Optional<PensionCase> getCaseByPpoNumber(String ppoNumber) {
        return repository.findByPpoNumber(ppoNumber);
    }

    public PensionCase updateStatus(Long id, String newStatus) {
        PensionCase existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pension case not found with id: " + id));
        existing.setStatus(newStatus.toUpperCase());
        return repository.save(existing);
    }

    public void deleteCase(Long id) {
        repository.deleteById(id);
    }

        public PensionCase updateCase(Long id, PensionCase updated) {
        PensionCase existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pension case not found with id: " + id));
        existing.setPpoNumber(updated.getPpoNumber());
        existing.setEmployeeName(updated.getEmployeeName());
        existing.setDepartment(updated.getDepartment());
        existing.setGpfNumber(updated.getGpfNumber());
        existing.setRetirementDate(updated.getRetirementDate());
        existing.setMonthlyPension(updated.getMonthlyPension());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus().toUpperCase());
        }
        return repository.save(existing);
    }

}
