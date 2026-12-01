package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/college") 
public class CollegeController {
    @GetMapping ("/collegename") 
    public String clg(){
        return "MTIET";
    }
    @GetMapping("/department")
    public String dep(){
        return "CSE";
    }
    @GetMapping ("/course")
    public String crsc(){
        return "java";
    }
    
}
