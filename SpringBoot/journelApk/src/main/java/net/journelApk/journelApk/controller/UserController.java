package net.journelApk.journelApk.controller;


import net.journelApk.journelApk.entity.User;

import net.journelApk.journelApk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping
    public List<User> getUsers() {
        return service.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody User user) {
        service.saveEntry(user);
    }

    @PutMapping
    public void updateUser(@RequestBody User user) {

       User userInDb= service.findByUsername(user.getUserName());
       if(userInDb!=null){
           userInDb.setUserName(user.getUserName());
           userInDb.setPassword(user.getPassword());
           service.saveEntry(user);
       }
    }


}