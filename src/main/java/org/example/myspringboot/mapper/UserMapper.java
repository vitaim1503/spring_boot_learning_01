package org.example.myspringboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.example.myspringboot.pojo.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper  extends BaseMapper<User> {

    // 新增
    void insertUser(User user);

    // 删除
    void deleteUser(Long id);

    // 根据 id 查询未删除用户
    User selectUserById(Long id);

    // 根据 用户名称 查询用户
    User selectUserByUsername(@Param("userName") String userName, @Param("userId") Integer userId);

    // 按需修改
    void updateUserSelective(@Param("user") User user);

    // 根据 手机号码 查询用户
    User selectUserByPhone(Integer phone);
}
