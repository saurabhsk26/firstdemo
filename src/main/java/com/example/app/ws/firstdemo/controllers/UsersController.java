package com.example.app.ws.firstdemo.controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UsersController {
    
    @GetMapping
    public String getUser(){
        return "retrieve uses";
    }

    @PostMapping
    public String createUser(){
        return "User created";
    }

    @PutMapping
    public String updateUser(){
        return "User Updated";
    }
    
    @DeleteMapping
    public String deleteUser(){
        return "Delete User";
    }

}
