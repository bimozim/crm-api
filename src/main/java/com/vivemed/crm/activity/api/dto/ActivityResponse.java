package com.vivemed.crm.activity.api.dto;

import com.vivemed.crm.activity.domain.Activity;
import com.vivemed.crm.activity.domain.ActivityStatus;
import com.vivemed.crm.activity.domain.ActivityType;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ActivityResponse(
        UUID id,
        UUID customerId,
        String customerName,
        UUID opportunityId,
        String opportunityTitle,
        String title,
        String description,
        ActivityType type,
        ActivityStatus status,
        OffsetDateTime scheduledAt,
        boolean hasTime,
        OffsetDateTime completedAt,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {

    public static ActivityResponse from(Activity activity) {
        UUID opportunityId = null;
        String opportunityTitle = null;

        if (activity.getOpportunity() != null) {
            opportunityId = activity.getOpportunity().getId();
            opportunityTitle = activity.getOpportunity().getTitle();
        }

        return new ActivityResponse(
                activity.getId(),
                activity.getCustomer() == null
                        ? null
                        : activity.getCustomer().getId(),
                activity.getCustomer() == null
                        ? null
                        : activity.getCustomer().getName(),
                opportunityId,
                opportunityTitle,
                activity.getTitle(),
                activity.getDescription(),
                activity.getType(),
                activity.getStatus(),
                activity.getScheduledAt(),
                activity.hasTime(),
                activity.getCompletedAt(),
                activity.getCreatedAt(),
                activity.getUpdatedAt()
        );
    }
}
