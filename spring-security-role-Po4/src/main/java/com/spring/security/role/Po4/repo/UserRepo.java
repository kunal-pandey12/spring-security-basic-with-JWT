package com.spring.security.role.Po4.repo;

import com.spring.security.role.Po4.entity.AppUser;
import com.spring.security.role.Po4.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<AppUser,Long> {

    Optional<AppUser> findByUsername(String name);
}
