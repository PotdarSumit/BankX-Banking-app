package com.bank_bankning_app.demo.controller;

import com.bank_bankning_app.demo.Entity.User;
import com.bank_bankning_app.demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private  UserService US1;

    public UserController(UserService US1){
        this.US1 = US1;
    }
    @GetMapping
    public  List<User> hello(){
        return US1.getUser();
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return US1.register(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> creds){
        try{
            User user = US1.login(creds.get("email"), creds.get("password"));
            return ResponseEntity.ok("Login Successful for: " + user.getFullName());
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("failed.." + e.getMessage());
        }

    }
}
