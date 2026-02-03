package org.example.myspringboot.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.annotation.Resource;
import org.example.myspringboot.common.Result;
import org.example.myspringboot.dto.UserPageQueryDTO;
import org.example.myspringboot.pojo.User;
import org.example.myspringboot.service.UserService;
import org.springframework.web.bind.annotation.*;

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

    // 删除用户
    @DeleteMapping("/deleteUser/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success();
    }

    // 修改用户
    @PutMapping("/updateUser")
    public Result<Void> updateUser(@RequestBody User user) {
        userService.updateUserSelective(user);
        return Result.success();
    }

    // 分页查询
    @PostMapping("/page")
    public IPage<User> queryUserPageByMP(@RequestBody UserPageQueryDTO queryDTO) {
        return userService.queryUserPageByMP(queryDTO);
    }
}
