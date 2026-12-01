package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class WelcomeController {
    @GetMapping("/welcome")
    public String call(){
        return "welcome to spring boot development";
    }
    @GetMapping ("/about")
    public String name(){
        return "dharani iam a cse B sction student int mtieat";
    }
    
}
