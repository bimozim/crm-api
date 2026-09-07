package com.vivemed.crm.opportunity.application;

import com.vivemed.crm.common.exception.ResourceNotFoundException;
import com.vivemed.crm.customer.domain.Customer;
import com.vivemed.crm.customer.infrastructure.persistence.CustomerRepository;
import com.vivemed.crm.opportunity.api.dto.CreateOpportunityRequest;
import com.vivemed.crm.opportunity.api.dto.OpportunityResponse;
import com.vivemed.crm.opportunity.domain.Opportunity;
import com.vivemed.crm.opportunity.domain.OpportunityStage;
import com.vivemed.crm.opportunity.infrastructure.persistence.OpportunityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OpportunityService {

    private final OpportunityRepository opportunityRepository;
    private final CustomerRepository customerRepository;

    public OpportunityService(
            OpportunityRepository opportunityRepository,
            CustomerRepository customerRepository
    ) {
        this.opportunityRepository = opportunityRepository;
        this.customerRepository = customerRepository;
    }

    @Transactional
    public OpportunityResponse create(
            CreateOpportunityRequest request
    ) {
        Customer customer = customerRepository
                .findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado"
                ));

        Opportunity opportunity = new Opportunity(
                customer,
                request.title().trim(),
                request.value(),
                request.expectedCloseDate(),
                normalizeNullable(request.notes())
        );

        Opportunity savedOpportunity =
                opportunityRepository.saveAndFlush(opportunity);

        return OpportunityResponse.from(savedOpportunity);
    }

    @Transactional(readOnly = true)
    public List<OpportunityResponse> list() {
        return opportunityRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(OpportunityResponse::from)
                .toList();
    }

    @Transactional
    public OpportunityResponse update(
            UUID id,
            CreateOpportunityRequest request
    ) {
        Opportunity opportunity = findOpportunityById(id);
        Customer customer = customerRepository
                .findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado"
                ));

        opportunity.updateDetails(
                customer,
                request.title().trim(),
                request.value(),
                request.expectedCloseDate(),
                normalizeNullable(request.notes())
        );

        return OpportunityResponse.from(
                opportunityRepository.saveAndFlush(opportunity)
        );
    }

    @Transactional
    public OpportunityResponse move(
            UUID id,
            OpportunityStage stage
    ) {
        Opportunity opportunity = findOpportunityById(id);

        opportunity.moveTo(stage);

        Opportunity updatedOpportunity =
                opportunityRepository.saveAndFlush(opportunity);

        return OpportunityResponse.from(updatedOpportunity);
    }

    private Opportunity findOpportunityById(UUID id) {
        return opportunityRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Oportunidade não encontrada"
                ));
    }

    private String normalizeNullable(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
