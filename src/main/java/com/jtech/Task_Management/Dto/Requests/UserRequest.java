package com.jtech.Task_Management.Dto.Requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class UserRequest {
    private String firstName;
    private String surname;
    private String password;
    private String email;
    private String phone;
}
