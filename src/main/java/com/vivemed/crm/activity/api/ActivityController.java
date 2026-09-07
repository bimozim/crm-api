package com.vivemed.crm.activity.api;

import com.vivemed.crm.activity.api.dto.ActivityResponse;
import com.vivemed.crm.activity.api.dto.CreateActivityRequest;
import com.vivemed.crm.activity.application.ActivityService;
import com.vivemed.crm.activity.domain.ActivityStatus;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/activities")
public class ActivityController {

    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ActivityResponse create(
            @Valid @RequestBody CreateActivityRequest request
    ) {
        return activityService.create(request);
    }

    @GetMapping
    public List<ActivityResponse> list(
            @RequestParam(required = false) ActivityStatus status
    ) {
        return activityService.list(status);
    }

    @GetMapping("/{id}")
    public ActivityResponse findById(
            @PathVariable UUID id
    ) {
        return activityService.findById(id);
    }

    @PatchMapping("/{id}/complete")
    public ActivityResponse complete(
            @PathVariable UUID id
    ) {
        return activityService.complete(id);
    }

    @PatchMapping("/{id}/cancel")
    public ActivityResponse cancel(
            @PathVariable UUID id
    ) {
        return activityService.cancel(id);
    }

    @PatchMapping("/{id}/reopen")
    public ActivityResponse reopen(
            @PathVariable UUID id
    ) {
        return activityService.reopen(id);
    }
}