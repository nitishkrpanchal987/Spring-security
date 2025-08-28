package com.nitish.springSecurity.service;

import com.nitish.springSecurity.dto.UserDTO;
import com.nitish.springSecurity.model.User;

import java.util.List;

public interface IUserService {
    void updateUserRole(Long userId, String roleName);

    List<User> getAllUsers();

    UserDTO getUserById(Long id);
}
