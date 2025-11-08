package com.ratnesh.activity_service.repository;


import com.ratnesh.activity_service.models.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityRepository extends MongoRepository<Activity, String> {
}
