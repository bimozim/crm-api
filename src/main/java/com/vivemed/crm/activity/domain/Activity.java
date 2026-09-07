package com.vivemed.crm.activity.domain;

import com.vivemed.crm.customer.domain.Customer;
import com.vivemed.crm.opportunity.domain.Opportunity;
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

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "opportunity_id")
    private Opportunity opportunity;

    @Column(length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActivityType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActivityStatus status;

    @Column(name = "scheduled_at", nullable = false)
    private OffsetDateTime scheduledAt;

    @Column(name = "has_time", nullable = false)
    private boolean hasTime;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Activity() {
        // Construtor exigido pelo JPA
    }

    public Activity(
            Customer customer,
            Opportunity opportunity,
            String title,
            String description,
            ActivityType type,
            OffsetDateTime scheduledAt,
            boolean hasTime
    ) {
        this.id = UUID.randomUUID();
        this.customer = customer;
        this.opportunity = opportunity;
        this.title = title;
        this.description = description;
        this.type = type;
        this.status = ActivityStatus.PENDING;
        this.scheduledAt = scheduledAt;
        this.hasTime = hasTime;
    }

    @PrePersist
    private void beforeInsert() {
        OffsetDateTime now = OffsetDateTime.now();

        if (id == null) {
            id = UUID.randomUUID();
        }

        if (status == null) {
            status = ActivityStatus.PENDING;
        }

        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    private void beforeUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public void complete() {
        this.status = ActivityStatus.COMPLETED;
        this.completedAt = OffsetDateTime.now();
    }

    public void cancel() {
        this.status = ActivityStatus.CANCELED;
        this.completedAt = null;
    }

    public void reopen() {
        this.status = ActivityStatus.PENDING;
        this.completedAt = null;
    }

    public void updateDetails(
            Customer customer,
            Opportunity opportunity,
            String title,
            String description,
            ActivityType type,
            OffsetDateTime scheduledAt
    ) {
        this.customer = customer;
        this.opportunity = opportunity;
        this.title = title;
        this.description = description;
        this.type = type;
        this.scheduledAt = scheduledAt;
    }

    public UUID getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Opportunity getOpportunity() {
        return opportunity;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ActivityType getType() {
        return type;
    }

    public ActivityStatus getStatus() {
        return status;
    }

    public OffsetDateTime getScheduledAt() {
        return scheduledAt;
    }

    public boolean hasTime() {
        return hasTime;
    }

    public OffsetDateTime getCompletedAt() {
        return completedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }
}
