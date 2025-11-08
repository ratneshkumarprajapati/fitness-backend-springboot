package com.ratnesh.ai_service.services;

import com.ratnesh.ai_service.model.Recommendation;
import com.ratnesh.ai_service.repository.RecommendationRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationService {
    private RecommendationRepository recommendationRepository;
    public List<Recommendation> getRecommendations(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public Recommendation getActivityRecommendations(String activityId) {
        return recommendationRepository.findByActivityId(activityId)
                .orElseThrow(()-> new RuntimeException("No recommendations found for activityId: " + activityId));
    }
}
