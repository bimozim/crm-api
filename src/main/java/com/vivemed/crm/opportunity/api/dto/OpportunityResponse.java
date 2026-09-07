package com.vivemed.crm.opportunity.api.dto;

import com.vivemed.crm.opportunity.domain.Opportunity;
import com.vivemed.crm.opportunity.domain.OpportunityStage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record OpportunityResponse(
        UUID id,
        UUID customerId,
        String customerName,
        String title,
        BigDecimal value,
        OpportunityStage stage,
        LocalDate expectedCloseDate,
        String notes,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {

    public static OpportunityResponse from(
            Opportunity opportunity
    ) {
        return new OpportunityResponse(
                opportunity.getId(),
                opportunity.getCustomer().getId(),
                opportunity.getCustomer().getName(),
                opportunity.getTitle(),
                opportunity.getValue(),
                opportunity.getStage(),
                opportunity.getExpectedCloseDate(),
                opportunity.getNotes(),
                opportunity.getCreatedAt(),
                opportunity.getUpdatedAt()
        );
    }
}