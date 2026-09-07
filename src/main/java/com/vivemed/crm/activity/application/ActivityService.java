package com.vivemed.crm.activity.application;

import com.vivemed.crm.activity.api.dto.ActivityResponse;
import com.vivemed.crm.activity.api.dto.CreateActivityRequest;
import com.vivemed.crm.activity.domain.Activity;
import com.vivemed.crm.activity.domain.ActivityStatus;
import com.vivemed.crm.activity.infrastructure.persistence.ActivityRepository;
import com.vivemed.crm.common.exception.ResourceNotFoundException;
import com.vivemed.crm.customer.domain.Customer;
import com.vivemed.crm.customer.infrastructure.persistence.CustomerRepository;
import com.vivemed.crm.opportunity.domain.Opportunity;
import com.vivemed.crm.opportunity.infrastructure.persistence.OpportunityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final CustomerRepository customerRepository;
    private final OpportunityRepository opportunityRepository;

    public ActivityService(
            ActivityRepository activityRepository,
            CustomerRepository customerRepository,
            OpportunityRepository opportunityRepository
    ) {
        this.activityRepository = activityRepository;
        this.customerRepository = customerRepository;
        this.opportunityRepository = opportunityRepository;
    }

    @Transactional
    public ActivityResponse create(CreateActivityRequest request) {
        Customer customer = findOptionalCustomer(request.customerId());

        Opportunity opportunity = findOptionalOpportunity(
                request.opportunityId(),
                customer
        );

        Activity activity = new Activity(
                customer,
                opportunity,
                normalizeNullable(request.title()),
                normalizeNullable(request.description()),
                request.type(),
                request.scheduledAt(),
                request.hasTime()
        );

        Activity savedActivity =
                activityRepository.saveAndFlush(activity);

        return ActivityResponse.from(savedActivity);
    }

    @Transactional(readOnly = true)
    public List<ActivityResponse> list(ActivityStatus status) {
        List<Activity> activities;

        if (status == null) {
            activities =
                    activityRepository.findAllByOrderByScheduledAtAsc();
        } else {
            activities =
                    activityRepository
                            .findByStatusOrderByScheduledAtAsc(status);
        }

        return activities
                .stream()
                .map(ActivityResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ActivityResponse findById(UUID id) {
        return ActivityResponse.from(findActivityById(id));
    }

    @Transactional
    public ActivityResponse complete(UUID id) {
        Activity activity = findActivityById(id);

        activity.complete();

        Activity updatedActivity =
                activityRepository.saveAndFlush(activity);

        return ActivityResponse.from(updatedActivity);
    }

    @Transactional
    public ActivityResponse cancel(UUID id) {
        Activity activity = findActivityById(id);

        activity.cancel();

        Activity updatedActivity =
                activityRepository.saveAndFlush(activity);

        return ActivityResponse.from(updatedActivity);
    }

    @Transactional
    public ActivityResponse reopen(UUID id) {
        Activity activity = findActivityById(id);

        activity.reopen();

        Activity updatedActivity =
                activityRepository.saveAndFlush(activity);

        return ActivityResponse.from(updatedActivity);
    }

    private Activity findActivityById(UUID id) {
        return activityRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Atividade não encontrada"
                ));
    }

    private Opportunity findOptionalOpportunity(
            UUID opportunityId,
            Customer customer
    ) {
        if (opportunityId == null) {
            return null;
        }

        Opportunity opportunity = opportunityRepository
                .findById(opportunityId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Oportunidade não encontrada"
                ));

        if (customer != null
                && !opportunity.getCustomer().getId().equals(customer.getId())) {
            throw new IllegalArgumentException(
                    "A oportunidade não pertence ao cliente informado"
            );
        }

        return opportunity;
    }

    private Customer findOptionalCustomer(UUID customerId) {
        if (customerId == null) {
            return null;
        }

        return customerRepository
                .findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado"
                ));
    }

    private String normalizeNullable(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
