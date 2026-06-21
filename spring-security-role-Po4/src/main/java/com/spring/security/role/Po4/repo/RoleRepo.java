package com.spring.security.role.Po4.repo;

import com.spring.security.role.Po4.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role,Long> {

    Optional<Role>findByName(String name);
}
