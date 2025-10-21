package com.jtech.Task_Management.Dto.Responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UserResponse {
    private Long userId;
    private String firstName;
    private String surname;
    private String email;
    private String phone;
}
