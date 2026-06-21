package com.spring.security.role.Po4.service;

import com.spring.security.role.Po4.dto.UserListRequest;
import com.spring.security.role.Po4.dto.UserRequest;
import com.spring.security.role.Po4.entity.AppUser;
import com.spring.security.role.Po4.entity.Role;
import com.spring.security.role.Po4.repo.RoleRepo;
import com.spring.security.role.Po4.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder encoder;

    public void saveUsers(UserListRequest userRequest) {

        for (UserRequest request : userRequest.getUsers()) {

            AppUser user = new AppUser();
            user.setUsername(request.getUsername());
            user.setPassword(encoder.encode(request.getPassword()));
            user.setEnabled(true);

            Set<Role> roleSet = new HashSet<>();

            for (String roleName : request.getRoles()) {

                Role role = roleRepo.findByName(roleName)
                        .orElseGet(() -> {
                            Role newRole = new Role();
                            newRole.setName(roleName);
                            return roleRepo.save(newRole);
                        });

                roleSet.add(role);
            }

            user.setRole(roleSet);
            userRepo.save(user);
        }
    }}