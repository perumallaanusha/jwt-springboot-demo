package com.gprec.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        // Dummy validation
        if (request.getUsername().equals("anusha") &&
                request.getPassword().equals("1234")) {

            return jwtUtil.generateToken(request.getUsername());
        }

        return "Invalid Credentials";
    }
}
