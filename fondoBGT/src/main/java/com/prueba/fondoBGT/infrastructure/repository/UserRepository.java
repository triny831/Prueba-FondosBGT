package com.prueba.fondoBGT.infrastructure.repository;

import com.prueba.fondoBGT.domain.model.User;
import com.prueba.fondoBGT.infrastructure.repository.entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<UserEntity> findByUsername(String username);
}
