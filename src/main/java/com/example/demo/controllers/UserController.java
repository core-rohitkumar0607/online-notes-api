package com.example.demo.controllers;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.UserServices;
import com.example.demo.entities.User;

import jakarta.validation.Valid;

	@RestController
	@RequestMapping("/users")
	public class UserController {

	    @Autowired
	    private UserServices userServices;

	    @PostMapping
	    public User createUser(@Valid @RequestBody User user){
	        return userServices.createUser(user);
	    }

	    @GetMapping
	    public List<User> getAllUsers(){
	        return userServices.getAllUser();
	    }

	    @GetMapping("/{id}")
	    public User getUserById(@PathVariable Long id){
	        return userServices.getUserdetail(id);
	    }
	}

