package com.pag.entitlement.services;

import com.pag.entitlement.models.entities.GrievanceTicket;
import com.pag.entitlement.repositories.GrievanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceService {

    private final GrievanceRepository repository;

    public GrievanceService(GrievanceRepository repository) {
        this.repository = repository;
    }

    public GrievanceTicket submitTicket(GrievanceTicket ticket) {
        return repository.save(ticket);
    }

    public List<GrievanceTicket> getAllTickets() {
        return repository.findAll();
    }

    public Optional<GrievanceTicket> getByTicketNumber(String ticketNumber) {
        return repository.findByTicketNumber(ticketNumber);
    }

    public GrievanceTicket updateStatus(Long id, String newStatus) {
        GrievanceTicket existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        existing.setStatus(newStatus.toUpperCase());
        return repository.save(existing);
    }

    public void deleteTicket(Long id) {
        repository.deleteById(id);
    }

        public GrievanceTicket updateTicket(Long id, GrievanceTicket updated) {
        GrievanceTicket existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
        existing.setTicketNumber(updated.getTicketNumber());
        existing.setEmployeeName(updated.getEmployeeName());
        existing.setCategory(updated.getCategory());
        existing.setDescription(updated.getDescription());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus().toUpperCase());
        }
        return repository.save(existing);
    }

    public List<GrievanceTicket> getByCategory(String category) {
        return repository.findByCategory(category.toUpperCase());
    }


}
