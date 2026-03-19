package com.example.SmartExpenseTracker.Service;

import com.example.SmartExpenseTracker.Repository.CategoryRepo;
import com.example.SmartExpenseTracker.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo repo;

    public Category addcategory(Category category){
        return repo.save(category);
    }
    public List<Category> getalldetails(){
        return repo.findAll();
    }


}
