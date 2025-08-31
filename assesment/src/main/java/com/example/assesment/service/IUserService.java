package com.example.assesment.service;
import com.example.assesment.model.User;

import java.util.List;

public interface IUserService {

    List<User> loadUsers();

    List<User> searchUsers(String text);

    User findById(Long id);
    User findByEmail(String email);
}
