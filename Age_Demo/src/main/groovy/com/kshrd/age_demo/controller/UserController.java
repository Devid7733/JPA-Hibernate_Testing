package com.kshrd.age_demo.controller;

import com.kshrd.age_demo.dto.UserCreateRequest;
import com.kshrd.age_demo.entity.User;
import com.kshrd.age_demo.service.UserService;
import io.swagger.v3.oas.models.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity createUser(@RequestBody UserCreateRequest request){
        User savedUser = userService.createUserWithOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @GetMapping("/by-email")
    public ResponseEntity<ApiResponse<Optional>> getByEmail(@RequestParam String email){
        Optional getEmail = userService.getUserByEmail(email);
        ApiResponse response = ApiResponse.builder
        return ResponseEntity.status(HttpStatus.FOUND).body(getEmail);
    }



}
