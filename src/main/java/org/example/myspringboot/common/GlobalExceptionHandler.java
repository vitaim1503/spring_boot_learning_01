package org.example.myspringboot.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：捕获所有 Controller 层的异常，返回友好结果
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获参数非法异常
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> handleIllegalArgumentException(IllegalArgumentException e) {
        // 使用枚举，返回 400 + 自定义提示
        return Result.error(ResultCode.PARAM_INVALID, e.getMessage());
    }

    // 捕获运行时异常
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e) {
        // 使用枚举，返回 500 + 默认提示
        return Result.error(ResultCode.SERVER_ERROR);
    }

    // 捕获所有异常
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        // 打印异常栈，便于后端排查
        e.printStackTrace();
        return Result.error(ResultCode.SERVER_ERROR);
    }
}