package org.example.myspringboot.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.myspringboot.pojo.User;

public interface UserMapper {
    void insertUser(User user);

    User selectUserByUsername(@Param("userName") String userName);
}
