package com.example.SmartExpenseTracker.Controller;

import com.example.SmartExpenseTracker.Service.UserService;
import com.example.SmartExpenseTracker.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService Service;

    @PutMapping("user")
    public void saveuser(@RequestBody User user){
        Service.savedeatils(user);
    }


    @GetMapping("Userdetails")
    public void getuserdetails(){
        Service.getUserdetails();
    }



}
