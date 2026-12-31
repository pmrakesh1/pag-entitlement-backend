package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.PensionCase;
import com.pag.entitlement.services.PensionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Pension cases, status & e-PPO */
@RestController
@RequestMapping("/api/pension")
public class PensionController {

    private final PensionService pensionService;

    public PensionController(PensionService pensionService) {
        this.pensionService = pensionService;
    }

    @GetMapping("/ping")
    public String ping() {
        return "PensionController is up";
    }

    @PostMapping
    public ResponseEntity<PensionCase> createCase(@RequestBody PensionCase pensionCase) {
        PensionCase saved = pensionService.createCase(pensionCase);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<PensionCase>> getAllCases() {
        return ResponseEntity.ok(pensionService.getAllCases());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PensionCase> getCaseById(@PathVariable Long id) {
        return pensionService.getCaseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/ppo/{ppoNumber}")
    public ResponseEntity<PensionCase> getByPpoNumber(@PathVariable String ppoNumber) {
        return pensionService.getCaseByPpoNumber(ppoNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PensionCase> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(pensionService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCase(@PathVariable Long id) {
        pensionService.deleteCase(id);
        return ResponseEntity.noContent().build();
    }

        @PutMapping("/{id}")
    public ResponseEntity<PensionCase> updateCase(@PathVariable Long id, @RequestBody PensionCase pensionCase) {
        return ResponseEntity.ok(pensionService.updateCase(id, pensionCase));
    }

}
