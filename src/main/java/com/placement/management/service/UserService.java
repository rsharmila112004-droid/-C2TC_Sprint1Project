package com.placement.management.service;

import java.util.List;

import com.placement.management.model.User;

public interface UserService {

    User registerUser(User user);

    User login(String name, String password);

    List<User> getAllUsers();
    
    User getUserById(Long id);

    User updateUser(User user);

    String deleteUser(Long id);

	

}

