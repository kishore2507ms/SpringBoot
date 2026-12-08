package com.learning.SpringSecEx.service;

import com.learning.SpringSecEx.model.UserPrincipal;
import com.learning.SpringSecEx.model.Users;
import com.learning.SpringSecEx.repo.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class MyUserDetailService {

    private UserRepo userRepo;


    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user =  userRepo.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User not found");
        }
        return new UserPrincipal(user);
    }
}
