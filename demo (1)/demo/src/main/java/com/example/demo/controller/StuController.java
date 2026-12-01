package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController 
@RequestMapping ("/students")
public class StuController {
    @GetMapping 
    public String allDetails(){
        return "student details";
    }
    @GetMapping ("/{id}")
    public String getid(@PathVariable int id){
        return "student id:"+id;
    }
    @PostMapping 
    public String displayStudent(@RequestParam String name){
        return "student added sucessfully"+name;
    }
    @PutMapping ("/{id}")
    public String update(@PathVariable int id,@RequestParam String name){
        return "student id "+id+"updated";
    }
    @DeleteMapping ("/{id}")
    public String delete(@PathVariable int id){
        return "student id "+id+ "deleted";
    }
    
}
