package com.pag.entitlement.models.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Pension case entity */
@Entity
@Table(name = "pension_case")
public class PensionCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ppo_number", unique = true, length = 50)
    private String ppoNumber;

    @Column(name = "employee_name", nullable = false, length = 100)
    private String employeeName;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "gpf_number", length = 50)
    private String gpfNumber;

    @Column(name = "retirement_date")
    private LocalDate retirementDate;

    @Column(name = "monthly_pension", precision = 12, scale = 2)
    private BigDecimal monthlyPension;

    @Column(name = "status", nullable = false, length = 30)
    private String status = "PENDING"; // PENDING, APPROVED, REJECTED, ISSUED

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null || this.status.isBlank()) {
            this.status = "PENDING";
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPpoNumber() { return ppoNumber; }
    public void setPpoNumber(String ppoNumber) { this.ppoNumber = ppoNumber; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getGpfNumber() { return gpfNumber; }
    public void setGpfNumber(String gpfNumber) { this.gpfNumber = gpfNumber; }

    public LocalDate getRetirementDate() { return retirementDate; }
    public void setRetirementDate(LocalDate retirementDate) { this.retirementDate = retirementDate; }

    public BigDecimal getMonthlyPension() { return monthlyPension; }
    public void setMonthlyPension(BigDecimal monthlyPension) { this.monthlyPension = monthlyPension; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
