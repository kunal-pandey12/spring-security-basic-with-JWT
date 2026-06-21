package com.spring.security.role.Po4.controller;

import com.spring.security.role.Po4.dto.UserListRequest;
import com.spring.security.role.Po4.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    private UserService userService;

    @PostMapping("/addUsers")
    public String addUsers(@RequestBody UserListRequest request) {
        userService.saveUsers(request);
        return "User added successfully";
    }

    @GetMapping("/public")
    public String publicMethod(){
        return "This is public method";
    }

    @GetMapping("/admin")
    public String adminMethod(){
        return "This is a admin method";
    }

    @GetMapping("/user")
    public String  userMethod(){
        return "This is a user Method";
    }
}
