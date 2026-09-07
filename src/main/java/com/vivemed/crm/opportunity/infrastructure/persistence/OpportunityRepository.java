package com.vivemed.crm.opportunity.infrastructure.persistence;

import com.vivemed.crm.opportunity.domain.Opportunity;
import com.vivemed.crm.opportunity.domain.OpportunityStage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OpportunityRepository
        extends JpaRepository<Opportunity, UUID> {

    List<Opportunity> findAllByOrderByCreatedAtDesc();

    List<Opportunity> findByStageOrderByCreatedAtDesc(
            OpportunityStage stage
    );
}