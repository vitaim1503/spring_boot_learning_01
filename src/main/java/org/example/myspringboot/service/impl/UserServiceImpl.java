package org.example.myspringboot.service.impl;

import jakarta.annotation.Resource;
import org.example.myspringboot.mapper.UserMapper;
import org.example.myspringboot.pojo.User;
import org.example.myspringboot.service.UserService;
import org.example.myspringboot.util.date.DateUtil;
import org.example.myspringboot.util.security.PasswordEncoderUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {

    @Resource
    public UserMapper userMapper;

    @Resource
    private PasswordEncoderUtil passwordEncoderUtil;


    @Override
    public void insertUser(User user) {
        try {
            if (user == null) {
                throw new IllegalArgumentException("用户信息不能为空!");
            }
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                throw new IllegalArgumentException("用户密码不能为空!");
            }
            String userName = user.getUserName();
            if (userName == null || userName.trim().isEmpty()) {
                throw new IllegalArgumentException("用户名称不能为空!");
            }
            String validUserName = userName.trim();
            User existingUser = userMapper.selectUserByUsername(validUserName);
            if (existingUser != null) {
                throw new RuntimeException("用户名【" + validUserName + "】已存在,无法重复新增");
            }
            // 设置加密密码
            String rawPassword = user.getPassword();
            String encodedPassword = passwordEncoderUtil.encodePassword(rawPassword);
            user.setPassword(encodedPassword);
            // 设置创建时间
            String currentTime = DateUtil.getCurrentTimeStr();
            user.setCreateTime(currentTime);
            user.setStatus(1); // 默认状态为 1 启用
            user.setDeleted(0); // 默认删除状态为 0 未删除
            userMapper.insertUser(user);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("新增用户失败：" + e.getMessage(), e);
        }
    }
}
