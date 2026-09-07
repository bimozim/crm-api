package com.vivemed.crm.opportunity.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreateOpportunityRequest(

        @NotNull(message = "O cliente é obrigatório")
        UUID customerId,

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String title,

        @NotNull(message = "O valor é obrigatório")
        @DecimalMin(
                value = "0.00",
                message = "O valor não pode ser negativo"
        )
        BigDecimal value,

        LocalDate expectedCloseDate,

        @Size(max = 5000, message = "As observações são muito extensas")
        String notes
) {
}