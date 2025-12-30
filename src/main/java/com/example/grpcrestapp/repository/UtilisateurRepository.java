package com.example.grpcrestapp.repository;

import com.example.grpcrestapp.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    @Query("SELECT u FROM Utilisateur u WHERE u.username = :username AND u.password = :password")
    public Utilisateur findByUserNameAndPassWord(@Param("username") String userName, 
                                                   @Param("password") String passWord);
}

