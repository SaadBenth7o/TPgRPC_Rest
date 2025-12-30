package com.example.grpcrestapp;

import com.example.grpcrestapp.entity.Utilisateur;
import com.example.grpcrestapp.repository.UtilisateurRepository;
import com.example.grpcrestapp.service.UserService;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrpcRestAppApplication implements CommandLineRunner {
    @Autowired
    UtilisateurRepository utilisateurRepository;
    
    @Autowired
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(GrpcRestAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Utilisateur util1 = Utilisateur.builder()
                .username("admin")
                .password("password")
                .build();
        utilisateurRepository.save(util1);
        
        Utilisateur util2 = Utilisateur.builder()
                .username("user")
                .password("1234")
                .build();
        utilisateurRepository.save(util2);

        Server server = ServerBuilder.forPort(9091)
                .addService(userService)
                .build()
                .start();
        System.out.println("Server Started on port: " + server.getPort());
        server.awaitTermination();
    }
}

