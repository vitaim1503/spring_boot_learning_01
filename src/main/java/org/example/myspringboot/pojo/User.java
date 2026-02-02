package org.example.myspringboot.pojo;


import lombok.Data;

@Data
public class User {
    private Integer id;
    private String userName;
    private String password;
    private Integer age;
    private Integer sex;
    private String email;
    private String phone;
    private String address;
    private String createTime;
    private Integer status;
    private Integer deleted;
    private String birthday;

}
