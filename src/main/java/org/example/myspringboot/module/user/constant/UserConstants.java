package org.example.myspringboot.module.user.constant;

public class UserConstants {
    // 异常提示常量
    public static final String USER_INFO_NOT_NULL = "用户信息不能为空!";
    public static final String PASSWORD_NOT_NULL = "用户密码不能为空!";
    public static final String USER_NAME_NOT_NULL = "用户名称不能为空!";
    public static final String INVALID_USER_ID = "无效用户ID：ID不能为空且必须大于0!";
    public static final String USER_ID_NOT_NULL = "用户ID不能为空!";
    public static final String USER_NOT_EXIST = "该用户不存在或已被删除，无需重复删除!";
    public static final String QUERY_USER_PAGE_FAILED = "查询用户分页失败!";

    // 业务提示常量
    public static final String ADD_USER_FAILED = "新增用户失败：";
    public static final String DELETE_USER_FAILED = "删除用户失败：";
    public static final String UPDATE_USER_FAILED = "修改用户失败：";

    // 补充用户名已存在的常量
    public static final String USER_NAME_EXIST_PREFIX = "用户名【";
    public static final String USER_NAME_EXIST_SUFFIX = "】已存在,无法重复新增";
    public static final String USER_NAME_EXIST_UPDATE_SUFFIX = "】已存在,无法修改";
}