package com.ratnesh.activity_service.services;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class UserValidateService {
    private final WebClient userServiceWebClient;
    public boolean validateUser(String userId){
        try {
            Boolean isValid = userServiceWebClient.get()
                    .uri("/api/users/validate/{userId}", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            return isValid != null && isValid;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
