package com.example.grpcrestapp.config;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import stub.AuthenticationGrpc;

@Configuration
public class ClientConfig {
    @Bean
    public ManagedChannel grpcChannel() {
        return ManagedChannelBuilder
                .forAddress("localhost", 9091)
                .usePlaintext()
                .build();
    }

    @Bean
    public AuthenticationGrpc.AuthenticationBlockingStub userServiceStub(ManagedChannel channel) {
        return AuthenticationGrpc.newBlockingStub(channel);
    }
}

