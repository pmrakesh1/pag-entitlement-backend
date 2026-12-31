package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.GrievanceTicket;
import com.pag.entitlement.services.GrievanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Grievance submission & tracking */
@RestController
@RequestMapping("/api/grievance")
public class GrievanceController {

    private final GrievanceService grievanceService;

    /**public GrievanceController(GrievanceService grievanceService) {
        this.grievanceService = grievanceService;
    }***/

    @GetMapping("/ping")
    public String ping() {
        return "GrievanceController is up";
    }

    @PostMapping
    public ResponseEntity<GrievanceTicket> submitTicket(@RequestBody GrievanceTicket ticket) {
        return ResponseEntity.status(HttpStatus.CREATED).body(grievanceService.submitTicket(ticket));
    }

    /***@GetMapping
    public ResponseEntity<List<GrievanceTicket>> getAllTickets() {
        return ResponseEntity.ok(grievanceService.getAllTickets());
    } ***/
       //private final GrievanceService grievanceService;
    private final com.pag.entitlement.repositories.AppUserRepository userRepository;

    public GrievanceController(GrievanceService grievanceService,
                               com.pag.entitlement.repositories.AppUserRepository userRepository) {
        this.grievanceService = grievanceService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<GrievanceTicket>> getAllTickets(
            org.springframework.security.core.Authentication auth) {
        var user = userRepository.findByUsername(auth.getName()).orElse(null);
        if (user == null || "ADMIN".equalsIgnoreCase(user.getRole())
                || user.getDepartment() == null || "ALL".equalsIgnoreCase(user.getDepartment())) {
            return ResponseEntity.ok(grievanceService.getAllTickets());
        }
        return ResponseEntity.ok(grievanceService.getByCategory(user.getDepartment()));
    }


    

    @GetMapping("/ticket/{ticketNumber}")
    public ResponseEntity<GrievanceTicket> getByTicketNumber(@PathVariable String ticketNumber) {
        return grievanceService.getByTicketNumber(ticketNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<GrievanceTicket> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(grievanceService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        grievanceService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

        @PutMapping("/{id}")
    public ResponseEntity<GrievanceTicket> updateTicket(@PathVariable Long id, @RequestBody GrievanceTicket ticket) {
        return ResponseEntity.ok(grievanceService.updateTicket(id, ticket));
    }

}
