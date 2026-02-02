package org.example.myspringboot.controller;


import jakarta.annotation.Resource;
import org.example.myspringboot.common.Result;
import org.example.myspringboot.pojo.User;
import org.example.myspringboot.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;


    // 新增用户
    @PostMapping("/insertUser")
    public Result<Void> insertUser(@RequestBody User user) {
        userService.insertUser(user);
        return Result.success();
    }
}
