package org.example.resfullapiite.controller;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.userDto.UserRequest;
import org.example.resfullapiite.dto.userDto.UserResponse;
import org.example.resfullapiite.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<UserResponse> getUsers() {
        return userService.getAllUsers();
    }
    @PostMapping
    public UserResponse createNew(@RequestBody UserRequest request){
        return userService.createUser(request);
    }
}
