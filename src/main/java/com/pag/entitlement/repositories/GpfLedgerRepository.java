package com.pag.entitlement.repositories;

import com.pag.entitlement.models.entities.GpfRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GpfLedgerRepository extends JpaRepository<GpfRecord, Long> {
    List<GpfRecord> findByGpfNumber(String gpfNumber);
}
