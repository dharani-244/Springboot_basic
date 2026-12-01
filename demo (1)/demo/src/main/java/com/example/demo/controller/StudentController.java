package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {
    @GetMapping ("/student")
    public String detail(){
        return "Student=101 name=dharani department=CSE";
    }
    @GetMapping("/student/name")
    public String name(){
        return "dharani";
    }
    @GetMapping("/student/department")
    public String dep(){
        return "CSE";
    }  
    @GetMapping ("student/{id}")
    public String id(@PathVariable int id){
        return "Student id:"+id;
    }
}
