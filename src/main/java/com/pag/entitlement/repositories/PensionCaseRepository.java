package com.pag.entitlement.repositories;

import com.pag.entitlement.models.entities.PensionCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PensionCaseRepository extends JpaRepository<PensionCase, Long> {
    Optional<PensionCase> findByPpoNumber(String ppoNumber);
    List<PensionCase> findByStatus(String status);
}
