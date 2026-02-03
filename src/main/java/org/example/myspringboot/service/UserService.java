package org.example.myspringboot.service;

import org.example.myspringboot.pojo.User;

public interface UserService {
    void insertUser(User user);
    void deleteUser(Long id);
    void updateUserSelective(User user);
}
