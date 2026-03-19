package com.example.SmartExpenseTracker.Service;

import com.example.SmartExpenseTracker.Repository.UserRepo;
import com.example.SmartExpenseTracker.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    public UserRepo getRepo() {
        return repo;
    }

    public void setRepo(UserRepo repo) {
        this.repo = repo;
    }
    public void savedeatils(User user){
        repo.save(user);
    }
    public List<User> getUserdetails(){
        return repo.findAll();
    }

}
