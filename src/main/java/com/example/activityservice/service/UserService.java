package com.example.activityservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor

public class UserService {
	public WebClient userServiceWebClient;
	public boolean validateUser(String userId) {
        try {
            return Boolean.TRUE.equals(
                userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block()
            );
        } catch (WebClientResponseException.NotFound e) {
            return false;
        }
    }
	

}
