package com.vivemed.crm.opportunity.api;

import com.vivemed.crm.opportunity.api.dto.CreateOpportunityRequest;
import com.vivemed.crm.opportunity.api.dto.MoveOpportunityRequest;
import com.vivemed.crm.opportunity.api.dto.OpportunityResponse;
import com.vivemed.crm.opportunity.application.OpportunityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/opportunities")
public class OpportunityController {

    private final OpportunityService opportunityService;

    public OpportunityController(
            OpportunityService opportunityService
    ) {
        this.opportunityService = opportunityService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OpportunityResponse create(
            @Valid @RequestBody CreateOpportunityRequest request
    ) {
        return opportunityService.create(request);
    }

    @GetMapping
    public List<OpportunityResponse> list() {
        return opportunityService.list();
    }

    @PutMapping("/{id}")
    public OpportunityResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody CreateOpportunityRequest request
    ) {
        return opportunityService.update(id, request);
    }

    @PatchMapping("/{id}/stage")
    public OpportunityResponse move(
            @PathVariable UUID id,
            @Valid @RequestBody MoveOpportunityRequest request
    ) {
        return opportunityService.move(id, request.stage());
    }
}
