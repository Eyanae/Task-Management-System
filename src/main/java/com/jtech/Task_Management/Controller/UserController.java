package com.jtech.Task_Management.Controller;

import com.jtech.Task_Management.Dto.Requests.UserRequest;
import com.jtech.Task_Management.Dto.Requests.UserUpdateRequest;
import com.jtech.Task_Management.Service.UserService;
import com.jtech.Task_Management.Utils.ApiResponse;
import com.jtech.Task_Management.Utils.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UserController {
    private final UserService userService;
    private final GenericResponse genericResponse;

    public UserController(UserService userService, GenericResponse genericResponse) {
        this.userService = userService;
        this.genericResponse = genericResponse;
    }
    @PostMapping("/users")
    ResponseEntity<ApiResponse> addUser(@RequestBody UserRequest userRequest) {
        return genericResponse.response(userService.addUser(userRequest), HttpStatus.CREATED);
    }
    @GetMapping("/users/{userId}")
    ResponseEntity<ApiResponse> getUserByUserId(@PathVariable Long userId) {
        return genericResponse.response(userService.getUserById(userId), HttpStatus.OK);
    }
    @GetMapping("/users")
    ResponseEntity<ApiResponse> getAllUsers() {
        return genericResponse.response(userService.getAllUsers(),HttpStatus.OK);
    }
    @GetMapping("/users/by-email")
    ResponseEntity<ApiResponse> getUserByEmail(@RequestParam String email) {
        return genericResponse.response(userService.getUserByEmail(email), HttpStatus.OK);
    }
    @PutMapping("/users/{userId}")
    ResponseEntity<ApiResponse> updateUser(@PathVariable Long userId, @RequestBody UserUpdateRequest userUpdateRequest) {
        return genericResponse.response(userService.updateUser(userId,userUpdateRequest),HttpStatus.OK);
    }
    @DeleteMapping("/users/{userId}")
    ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId) {
        return genericResponse.response(userService.deleteUser(userId),HttpStatus.OK);
    }
}
