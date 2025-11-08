package com.ratnesh.activity_service.services;

import com.ratnesh.activity_service.dto.ActivityRequest;
import com.ratnesh.activity_service.dto.ActivityResponse;
import com.ratnesh.activity_service.models.Activity;
import com.ratnesh.activity_service.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserValidateService userValidateService;
    private final KafkaTemplate<String, ActivityResponse> kafkaTemplate;
    @Value("${kafka.topic.name}")
    private  String topicName;
    public ActivityResponse trackActivity(ActivityRequest activityRequest) {
        Boolean isValidUser=userValidateService.validateUser(activityRequest.getUserId());
        if (!isValidUser){
            throw new RuntimeException("Invalid User ID: "+activityRequest.getUserId());
        }
        Activity activity= Activity.builder()
                .userId(activityRequest.getUserId())
                .activityType(activityRequest.getActivityType())
                .duration(activityRequest.getDuration())
                .calories(activityRequest.getCalories())
                .startTime(activityRequest.getStartTime())
                .additionalData(activityRequest.getAdditionalData())
                .build();
        Activity savedActivity=activityRepository.save(activity);
        try {
            kafkaTemplate.send(topicName, getActivityResponse(savedActivity));
        } catch (Exception e) {
            throw new RuntimeException("Failed to send activity data to Kafka", e);
        }
        return getActivityResponse(savedActivity);

    }

    private static ActivityResponse getActivityResponse(Activity savedActivity) {
        ActivityResponse activityResponse=new ActivityResponse();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setUserId(savedActivity.getUserId());
        activityResponse.setActivityType(savedActivity.getActivityType());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setCalories(savedActivity.getCalories());
        activityResponse.setStartTime(savedActivity.getStartTime().toString());
        activityResponse.setAdditionalData(savedActivity.getAdditionalData());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());
        return activityResponse;
    }
}
