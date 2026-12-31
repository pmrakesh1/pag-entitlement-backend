package com.pag.entitlement.repositories;

import com.pag.entitlement.models.entities.GrievanceTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GrievanceRepository extends JpaRepository<GrievanceTicket, Long> {
    Optional<GrievanceTicket> findByTicketNumber(String ticketNumber);
    List<GrievanceTicket> findByStatus(String status);
    List<GrievanceTicket> findByCategory(String category);

}
