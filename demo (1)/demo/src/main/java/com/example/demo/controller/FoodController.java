package com.example.demo.controller;

import java.util.ArrayList;
import com.example.demo.Model.Food;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/foods")
public class FoodController {
    ArrayList<Food> foods = new ArrayList<>();

    @GetMapping
    public ArrayList<Food> getAllFoods() {
        return foods;
    }

    @GetMapping("/{id}")
    public String getFoodById(@PathVariable int id) {

        for (Food f : foods) {
            if (f.getFoodID() == id) {
                return f.toString();
            }
        }

        return "Food ID not found!";
    }

    @GetMapping("/category")
    public ArrayList<Food> getByCategory(@RequestParam String category) {

        ArrayList<Food> result = new ArrayList<>();

        for (Food f : foods) {
            if (f.getCategory().equalsIgnoreCase(category)) {
                result.add(f);
            }
        }

        return result;
    }
    @PostMapping
    public String addFood(@RequestBody Food food) {
        foods.add(food);
        return "Food Added Successfully!";
    }
    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id,@RequestBody Food food) {

        for (Food f : foods) {

            if (f.getFoodID() == id) {

                f.setFoodName(food.getFoodName());
                f.setCategory(food.getCategory());
                f.setPrice(food.getPrice());

                return "Food Updated Successfully!";
            }
        }

        return "Food ID not found!";
    }
    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {

        for (Food f : foods) {

            if (f.getFoodID() == id) {

                foods.remove(f);

                return "Food Deleted Successfully!";
            }
        }

        return "Food ID not found!";
    }
}


    

