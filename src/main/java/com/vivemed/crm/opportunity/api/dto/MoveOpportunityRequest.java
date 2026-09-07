package com.vivemed.crm.opportunity.api.dto;

import com.vivemed.crm.opportunity.domain.OpportunityStage;
import jakarta.validation.constraints.NotNull;

public record MoveOpportunityRequest(

        @NotNull(message = "A etapa é obrigatória")
        OpportunityStage stage
) {
}