package com.example.SmartExpenseTracker.Service;

import com.example.SmartExpenseTracker.Repository.expensesRepo;
import com.example.SmartExpenseTracker.model.Expenses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class expensesService {
    @Autowired
    private expensesRepo repo;

    public void  addExpense(Expenses e){
       repo.save(e);
    }
    public List<Expenses> getAllExpenses(){
        return repo.findAll();
    }
    public Double getExpensesByMonth(int month){
        return repo.findTotalExpenseByMonth(month);
    }
    public List<Expenses> getExpensesByCategory(int id){
        return repo.findByCategory_Id(id);
    }



}
