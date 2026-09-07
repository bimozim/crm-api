package com.vivemed.crm.activity.api.dto;

import com.vivemed.crm.activity.domain.ActivityType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreateActivityRequest(

        UUID customerId,

        UUID opportunityId,

        @Size(
                max = 150,
                message = "O título deve possuir no máximo 150 caracteres"
        )
        String title,

        @Size(
                max = 2000,
                message = "A descrição deve possuir no máximo 2000 caracteres"
        )
        String description,

        @NotNull(message = "O tipo da atividade é obrigatório")
        ActivityType type,

        @NotNull(message = "A data da atividade é obrigatória")
        @FutureOrPresent(
                message = "A data da atividade não pode estar no passado"
        )
        OffsetDateTime scheduledAt,

        boolean hasTime

) {
}
