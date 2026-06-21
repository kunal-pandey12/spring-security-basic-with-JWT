package com.spring.security.role.Po4.controller;

import com.spring.security.role.Po4.service.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class JwtController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/generate-Token")
    public String generatedToken(@RequestParam String username,@RequestParam String pass){
        if ("admin".equals(username)&&"admin".equals(pass)){

            //generate
            return jwtUtil.generateToken(username);
        }
        else {
         return "Invalid credentials";
        }
    }

    @GetMapping("/fund")
    public String fundTransfer(@RequestHeader(value = "Authorization",required = false) String authaoriztionHeader){

        if (authaoriztionHeader!=null && authaoriztionHeader.startsWith("Bearer ")){
            String token=authaoriztionHeader.substring(7);

            if (jwtUtil.validateToken(token)){
                return "This is secure Api, Token valid";
            }
            else {
                    return "Invalid Token";
            }
        }
        else {
                return "Authorization header is missing";
        }
    }
}
