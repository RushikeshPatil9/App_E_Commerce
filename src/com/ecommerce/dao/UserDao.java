package com.ecommerce.dao;

import java.util.List;

import com.ecommerce.model.User;

public interface UserDao {
	
	boolean register(User user);
    User login(String username, String password);
    List<User> getAllUsers();
}


