package com.example.SmartExpenseTracker.Controller;

import com.example.SmartExpenseTracker.Service.CategoryService;
import com.example.SmartExpenseTracker.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Provider;

@RestController
public class CategoryController {
    @Autowired
    private CategoryService service;


    @PostMapping("Category")
    public void addcategory(@RequestBody Category category){
        service.addcategory(category);
    }


    @GetMapping("Categorydetails")
    public void getdetails(){
        service.getalldetails();
    }

}

