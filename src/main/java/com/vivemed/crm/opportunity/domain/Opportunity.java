package com.vivemed.crm.opportunity.domain;

import com.vivemed.crm.customer.domain.Customer;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "opportunities")
public class Opportunity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal value;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OpportunityStage stage;

    @Column(name = "expected_close_date")
    private LocalDate expectedCloseDate;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Opportunity() {
        // Construtor exigido pelo JPA
    }

    public Opportunity(
            Customer customer,
            String title,
            BigDecimal value,
            LocalDate expectedCloseDate,
            String notes
    ) {
        this.id = UUID.randomUUID();
        this.customer = customer;
        this.title = title;
        this.value = value;
        this.stage = OpportunityStage.LEAD;
        this.expectedCloseDate = expectedCloseDate;
        this.notes = notes;
    }

    @PrePersist
    private void beforeInsert() {
        OffsetDateTime now = OffsetDateTime.now();

        if (id == null) {
            id = UUID.randomUUID();
        }

        if (value == null) {
            value = BigDecimal.ZERO;
        }

        if (stage == null) {
            stage = OpportunityStage.LEAD;
        }

        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    private void beforeUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public void updateDetails(
            Customer customer,
            String title,
            BigDecimal value,
            LocalDate expectedCloseDate,
            String notes
    ) {
        this.customer = customer;
        this.title = title;
        this.value = value;
        this.expectedCloseDate = expectedCloseDate;
        this.notes = notes;
    }

    public void moveTo(OpportunityStage stage) {
        this.stage = stage;
    }

    public UUID getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getValue() {
        return value;
    }

    public OpportunityStage getStage() {
        return stage;
    }

    public LocalDate getExpectedCloseDate() {
        return expectedCloseDate;
    }

    public String getNotes() {
        return notes;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }
}