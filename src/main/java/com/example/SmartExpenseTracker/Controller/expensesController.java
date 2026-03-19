package com.example.SmartExpenseTracker.Controller;

import com.example.SmartExpenseTracker.Service.expensesService;
import com.example.SmartExpenseTracker.model.Expenses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class expensesController {
    @Autowired
    private expensesService Service;
    @PostMapping("Expenses")
    public void addExpenses(@RequestBody Expenses e){
        Service.addExpense(e);
    }

    @GetMapping("expensesdetails")
    public List<Expenses> getallexpenses(){
        return Service.getAllExpenses();
    }
    @PostMapping("/expenses/month/{month}")
    public void getExpensesByMonth(@PathVariable int month){
        Service.getExpensesByMonth(month);
    }

@PostMapping("/expenses/category/{id}")
    public void getExpensesByCategory(
            @PathVariable int id){
        Service.getExpensesByCategory(id);
}
}
