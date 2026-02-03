package org.example.myspringboot.dto;


import lombok.Data;

/**
 * 用户分页查询 DTO
 */
@Data
public class UserPageQueryDTO {
    private Integer pageNum;
    private Integer pageSize;
    private String userName;
    private Integer age;
    private Integer status;
    private Integer deleted;
}
