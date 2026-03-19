package com.example.SmartExpenseTracker.Repository;

import com.example.SmartExpenseTracker.model.Expenses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface expensesRepo extends JpaRepository<Expenses,Integer> {

    // month report
    @Query("SELECT SUM(e.amount) FROM Expenses e WHERE MONTH(e.date) = ?1")
    Double findTotalExpenseByMonth(int month);

    // category expenses
    List<Expenses> findByCategory_Id(int id);


}