package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.GpfRecord;
import com.pag.entitlement.services.GpfService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** GPF ledger, subscriptions & withdrawals */
@RestController
@RequestMapping("/api/gpf")
public class GpfController {

    private final GpfService gpfService;

    public GpfController(GpfService gpfService) {
        this.gpfService = gpfService;
    }

    @GetMapping("/ping")
    public String ping() {
        return "GpfController is up";
    }

    @PostMapping
    public ResponseEntity<GpfRecord> addRecord(@RequestBody GpfRecord record) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gpfService.addRecord(record));
    }

    @GetMapping
    public ResponseEntity<List<GpfRecord>> getAllRecords() {
        return ResponseEntity.ok(gpfService.getAllRecords());
    }

    @GetMapping("/number/{gpfNumber}")
    public ResponseEntity<List<GpfRecord>> getByGpfNumber(@PathVariable String gpfNumber) {
        return ResponseEntity.ok(gpfService.getByGpfNumber(gpfNumber));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        gpfService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

        @PutMapping("/{id}")
    public ResponseEntity<GpfRecord> updateRecord(@PathVariable Long id, @RequestBody GpfRecord record) {
        return ResponseEntity.ok(gpfService.updateRecord(id, record));
    }

}
