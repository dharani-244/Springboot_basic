package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class CalculateController {
    @GetMapping ("/calculate/add")
    public String add(@RequestParam int a,@RequestParam int b){
        return "add :"+(a+b);
    }
    @GetMapping ("/calculate/multiply")
    public String multi(@RequestParam int a,@RequestParam int b){
        return "Multiply :"+(a*b);
    }
}
