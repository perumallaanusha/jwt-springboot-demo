package com.gprec.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping("/register")
    public String register(@RequestBody UserRegisterRequest body) {

        String username = body.getUsername();
        String password = body.getPassword();

        return "User Registered: " + username;
    }

}
