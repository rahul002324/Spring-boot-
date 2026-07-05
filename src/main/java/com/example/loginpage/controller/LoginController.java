package com.example.loginpage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.loginpage.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService service;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model){

        if(service.login(username,password)){

            return "home";

        }else{

            model.addAttribute("error","Incorrect Username or Password");

            return "login";

        }

    }

}