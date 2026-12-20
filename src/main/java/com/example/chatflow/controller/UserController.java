package com.example.chatflow.controller;

import com.example.chatflow.dto.LoginResponse;
import com.example.chatflow.dto.UserDto;
import com.example.chatflow.dto.UserLoginRequest;
import com.example.chatflow.dto.UserRegister;
import com.example.chatflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto createUser(@RequestBody @Valid UserRegister userRegister) {
        return userService.createUser(userRegister);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid UserLoginRequest userLoginRequest) {
        String token = userService.login(userLoginRequest);
        return new LoginResponse(token);
    }


}
