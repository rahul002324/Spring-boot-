package com.example.loginpage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.loginpage.entity.User;
import com.example.loginpage.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public boolean login(String username,String password){

        User user=repo.findByUsernameAndPassword(username,password);

        return user!=null;
    }

}