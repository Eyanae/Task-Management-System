package com.jtech.Task_Management.Service;

import com.jtech.Task_Management.Dto.Requests.UserRequest;
import com.jtech.Task_Management.Dto.Requests.UserUpdateRequest;
import com.jtech.Task_Management.Dto.Responses.UserResponse;
import com.jtech.Task_Management.Model.User;
import com.jtech.Task_Management.Repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    public Long addUser(UserRequest user) {
    validateUserDetails(user);
    return userRepo.save(
            User.builder()
                    .firstName(user.getFirstName())
                    .surname(user.getSurname())
                    .password(user.getPassword())
                    .email(user.getEmail())
                    .phone(user.getPhone())
                    .build()
    ).getUserId();
    }
    public UserResponse getUserById(Long userId) {
        return userMapper(userRepo.findById(userId).
                orElseThrow(
                        () -> new IllegalArgumentException("User not found")
                ));
    }
    public User getUser(Long userId) {
        return userRepo.findById(userId).
                orElseThrow(
                        () -> new IllegalArgumentException("User not found")
                );
    }
    public UserResponse getUserByEmail(String email) {
        return userMapper(userRepo.findByEmail(email).
                orElseThrow(
                        () -> new IllegalArgumentException("User not found")
                ));
    }
    public List<UserResponse> getAllUsers() {
    return userRepo.findAll().stream()
            .map(this::userMapper)
            .collect(Collectors.toList());
    }
    public UserResponse updateUser(Long userId, UserUpdateRequest user) {
        User foundUser=userRepo.findById(userId).
                orElseThrow(
                        () -> new IllegalArgumentException("User not found")
                );
        foundUser.setFirstName(user.getFirstName());
        foundUser.setSurname(user.getSurname());
        foundUser.setEmail(user.getEmail());
        foundUser.setPhone(user.getPhone());
        return userMapper(userRepo.save(foundUser));

    }
    public Long deleteUser(Long userId) {
        User foundUser=userRepo.findById(userId).
                orElseThrow(
                        () -> new IllegalArgumentException("User not found")
                );
        userRepo.delete(foundUser);
        return foundUser.getUserId();
    }
    private UserResponse userMapper(User user) {
    return UserResponse.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();

    }
    private void validateUserDetails(UserRequest user) {
       if (userRepo.existsByEmail(user.getEmail())) {
           throw new IllegalArgumentException("User with the same email exists");
       }
       if (userRepo.existsByPhone(user.getPhone())) {
           throw new IllegalArgumentException("User with the same phone exists");
       }
    }


}
