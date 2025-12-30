package com.example.grpcrestapp.service;

import com.example.grpcrestapp.repository.UtilisateurRepository;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stub.AuthenticationGrpc;
import stub.LoginRequest;
import stub.LoginResponse;

@Service
public class UserService extends AuthenticationGrpc.AuthenticationImplBase {
    UtilisateurRepository utilisateurRepository;

    @Autowired
    public UserService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public void login(LoginRequest request, StreamObserver<LoginResponse> responseObserver) {
        String username = request.getUsername();
        String password = request.getPassword();
        LoginResponse.Builder reponse = LoginResponse.newBuilder();
        if (utilisateurRepository.findByUserNameAndPassWord(username, password) != null) {
            reponse.setMsgReponse("Success").setIdResponse(1);
        } else {
            reponse.setMsgReponse("Fail").setIdResponse(-1);
        }
        responseObserver.onNext(reponse.build());
        responseObserver.onCompleted();
    }
}

