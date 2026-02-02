package org.example.myspringboot.common;

import lombok.Data;

/**
 * 全局统一返回结果
 */
@Data
public class Result<T> {
    // 响应码: 200 成功 500 失败 400 参数错误
    private Integer code;
    // 响应信息: 成功/失败提示
    private String msg;
    // 响应参数: 返回给前端的业务数据
    private T data;

    // 静态方法: 快速构建成功结果(无数据)
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 静态方法: 快速构建成功结果(带数据)
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 静态方法: 快速构建失败结果
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }

    // 构造器私有化,通过静态方法创建对象
    private Result(Integer code,String msg,T data){
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
}
