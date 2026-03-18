package com.prueba.fondoBGT.infrastructure.repository.mapper;

import com.prueba.fondoBGT.domain.model.Role;
import com.prueba.fondoBGT.domain.model.User;
import com.prueba.fondoBGT.infrastructure.repository.entity.UserEntity;

import java.util.stream.Collectors;

public class UserMapper {

    public static User toDomain(UserEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setUsername(entity.getUsername());
        user.setPassword(entity.getPassword());
        user.setRoles(
                entity.getRoles()
                        .stream()
                        .map(Role::valueOf)
                        .collect(Collectors.toSet())
        );
        return user;
    }
}
