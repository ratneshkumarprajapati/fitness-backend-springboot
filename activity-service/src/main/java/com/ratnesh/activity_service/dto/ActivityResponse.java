package com.ratnesh.activity_service.dto;

import com.ratnesh.activity_service.models.ActivityType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;


@Data
public class ActivityResponse {
    private String id;
    private String userId;
    private ActivityType activityType;
    private Integer duration;
    private Integer calories;
    private String startTime;
    private Map<String, Object> additionalData;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
