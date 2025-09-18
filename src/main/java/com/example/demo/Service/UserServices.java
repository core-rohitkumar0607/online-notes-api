package com.example.demo.Service;

import java.util.List;

import com.example.demo.entities.User;

public interface UserServices {
	public User createUser(User user);
	public User getUserdetail(Long id);
	public List<User> getAllUser();
}
