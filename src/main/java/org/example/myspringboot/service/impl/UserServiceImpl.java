package org.example.myspringboot.service.impl;

import jakarta.annotation.Resource;
import org.example.myspringboot.mapper.UserMapper;
import org.example.myspringboot.module.user.constant.UserConstants;
import org.example.myspringboot.pojo.User;
import org.example.myspringboot.service.UserService;
import org.example.myspringboot.util.date.DateUtil;
import org.example.myspringboot.util.security.PasswordEncoderUtil;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {

    @Resource
    public UserMapper userMapper;

    @Resource
    private PasswordEncoderUtil passwordEncoderUtil;

    /**
     * 新增用户
     *
     * @param user 用户信息
     */
    @Override
    public void insertUser(User user) {
        try {
            if (user == null) {
                throw new IllegalArgumentException(UserConstants.USER_INFO_NOT_NULL);
            }
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                throw new IllegalArgumentException(UserConstants.PASSWORD_NOT_NULL);
            }
            String userName = user.getUserName();
            if (userName == null || userName.trim().isEmpty()) {
                throw new IllegalArgumentException(UserConstants.USER_NAME_NOT_NULL);
            }
            String validUserName = userName.trim();
            User existingUser = userMapper.selectUserByUsername(validUserName, user.getId());
            if (existingUser != null) {
                throw new RuntimeException(UserConstants.USER_NAME_EXIST_PREFIX + validUserName + UserConstants.USER_NAME_EXIST_SUFFIX);
            }
            // 设置加密密码
            String rawPassword = user.getPassword();
            String encodedPassword = passwordEncoderUtil.encodePassword(rawPassword);
            user.setPassword(encodedPassword);
            // 设置创建时间
            String currentTime = DateUtil.getCurrentTimeStr();
            user.setCreateTime(currentTime);
            userMapper.insertUser(user);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException(UserConstants.ADD_USER_FAILED + e.getMessage(), e);
        }
    }

    /**
     * 用户删除
     *
     * @param id 用户id
     */
    @Override
    public void deleteUser(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException(UserConstants.INVALID_USER_ID);
            }
            User user = userMapper.selectUserById(id);
            if (user == null) {
                throw new IllegalArgumentException(UserConstants.USER_NOT_EXIST);
            }
            userMapper.deleteUser(id);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException(UserConstants.DELETE_USER_FAILED + e.getMessage(), e);
        }
    }

    @Override
    public void updateUserSelective(User user) {
        try {
            if (user == null) {
                throw new IllegalArgumentException(UserConstants.USER_INFO_NOT_NULL);
            }
            Integer id = user.getId();
            if (id == null || id <= 0) {
                throw new IllegalArgumentException(UserConstants.INVALID_USER_ID);
            }
            String userName = user.getUserName();
            if (userName != null) {
                String validUserName = userName.trim();
                User existingUser = userMapper.selectUserByUsername(validUserName, user.getId());
                if (existingUser != null) {
                    throw new RuntimeException(UserConstants.USER_NAME_EXIST_PREFIX + validUserName + UserConstants.USER_NAME_EXIST_UPDATE_SUFFIX);
                }
            }
            userMapper.updateUserSelective(user);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException(UserConstants.UPDATE_USER_FAILED + e.getMessage(), e);
        }
    }

}
