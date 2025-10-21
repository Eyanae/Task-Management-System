package com.jtech.Task_Management.Utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class GenericResponse {
    String message="Success";
    public <T> ResponseEntity<ApiResponse> response(T body, HttpStatus status){
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .message(message)
                        .body(body)
                        .build(),status
        );
    }
}
