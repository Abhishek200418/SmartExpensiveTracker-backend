package com.example.SmartExpenseTracker.Repository;

import com.example.SmartExpenseTracker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category,Integer> {

}
