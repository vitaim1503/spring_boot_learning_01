package org.example.myspringboot.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.example.myspringboot.dto.UserPageQueryDTO;
import org.example.myspringboot.pojo.User;

public interface UserService {
    void insertUser(User user);

    void deleteUser(Long id);

    void updateUserSelective(User user);


    IPage<User> queryUserPageByMP(UserPageQueryDTO queryDTO);
}
