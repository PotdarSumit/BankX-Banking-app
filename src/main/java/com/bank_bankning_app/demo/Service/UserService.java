package com.bank_bankning_app.demo.Service;

import com.bank_bankning_app.demo.Entity.User;
import com.bank_bankning_app.demo.Repository.userInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private userInterface UserInterface;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public List<User> getUser(){
        return UserInterface.findAll();
    }

    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return UserInterface.save(user);
    }

    public User login(String email, String password){
        User user = UserInterface.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invaild Email or Password."));
        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Invaild email or password.");
        }
        return user;
    }
}
