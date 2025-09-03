package com.moadams.simplejavaapp;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {
    private List<User> users = new ArrayList<>();
    private int nextId = 1;

    public UserController(){
        users.add(new User(nextId++, "Michael", "michael@email.com"));
        users.add(new User(nextId++, "Adams", "adams@email.com"));
    }

    @GetMapping("/users")
    public List<User> getUsers(){
        return users;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user){
        user.setId(nextId++);
        users.add(user);
        return user;
    }

    @DeleteMapping("/users/{id}")
    public Map<String, String> deleteUser(@PathVariable int id){
        users.removeIf(u -> u.getId() == id);
        Map<String, String> response = new HashMap<>();
        response.put("message","User deleted successfully");
        return response;
    }




}
