package com.Project.Blog.users;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepositary extends JpaRepository<UserEntity,Long>{
    Optional<UserEntity> findByUsername(String username);
}
