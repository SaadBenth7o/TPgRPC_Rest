package com.example.grpcrestapp.controller;

import com.example.grpcrestapp.dto.UtilisateurDto;
import com.example.grpcrestapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import stub.AuthenticationGrpc;
import stub.LoginRequest;
import stub.LoginResponse;

@RestController
@RequestMapping("/api/user")
public class AuthController {
    @Autowired
    UserService userService;
    
    private final AuthenticationGrpc.AuthenticationBlockingStub userServiceStub;

    @Autowired
    public AuthController(AuthenticationGrpc.AuthenticationBlockingStub userServiceStub) {
        this.userServiceStub = userServiceStub;
    }

    @PostMapping("/login")
    public String login(@RequestBody UtilisateurDto utilisateur) {
        System.out.println("login");
        LoginRequest request = LoginRequest.newBuilder()
                .setUsername(utilisateur.username())
                .setPassword(utilisateur.password())
                .build();
        LoginResponse response = userServiceStub.login(request);
        return "Message: " + response.getMsgReponse() + ", ID: " + response.getIdResponse();
    }
}

