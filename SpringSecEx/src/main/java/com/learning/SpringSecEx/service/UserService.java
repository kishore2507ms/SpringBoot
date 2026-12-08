package com.learning.SpringSecEx.service;

import com.learning.SpringSecEx.model.Users;
import com.learning.SpringSecEx.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;


    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    public Users register(Users user){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return userRepo.save(user);
    }
}
