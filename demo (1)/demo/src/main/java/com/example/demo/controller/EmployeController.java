package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController 
public class EmployeController {
    @GetMapping ("/employee/{id}")
    public String getid(@PathVariable int id,@RequestParam String dep){
        return ("Employee ID :"+id+
        "\ndepartment :"+dep);
    }
   
    
}
