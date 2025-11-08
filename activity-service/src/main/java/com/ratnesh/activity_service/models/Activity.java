package com.ratnesh.activity_service.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "activities")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class Activity {
    private String id;
    private String userId;
    private ActivityType activityType;
    private int duration; // in minutes
    private int calories;
    private LocalDateTime startTime;
    @Field("matrics")
    private Map<String, Object> additionalData;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
