package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ProductController {
    @GetMapping ("product/search")
    public String search(@RequestParam String name){
        return "searching for product :"+name;
    }
    
}
