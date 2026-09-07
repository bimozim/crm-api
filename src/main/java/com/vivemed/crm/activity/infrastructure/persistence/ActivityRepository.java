package com.vivemed.crm.activity.infrastructure.persistence;

import com.vivemed.crm.activity.domain.Activity;
import com.vivemed.crm.activity.domain.ActivityStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ActivityRepository
        extends JpaRepository<Activity, UUID> {

    List<Activity> findAllByOrderByScheduledAtAsc();

    List<Activity> findByStatusOrderByScheduledAtAsc(
            ActivityStatus status
    );
}
