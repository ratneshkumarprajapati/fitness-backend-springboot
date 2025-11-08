package com.ratnesh.ai_service.services;

import com.ratnesh.ai_service.model.Activity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListner {
    private final ActivityAIService activityAIService;


    @KafkaListener(topics = "${kafka.topic.name}", groupId = "activity-processor-group")
    public void processActivityMessage(Activity activity) {
        log.info("Received activity message: {}", activity);
        activityAIService.generateRecommendation(activity);

    }

}
