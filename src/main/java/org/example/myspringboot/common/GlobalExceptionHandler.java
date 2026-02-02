package org.example.myspringboot.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：捕获所有 Controller 层的异常，返回友好结果
 */
@RestControllerAdvice // 注解表示：处理所有 @RestController 中的异常
public class GlobalExceptionHandler {

    // 第一步：捕获业务中自定义的参数异常（IllegalArgumentException：用户名重复、参数为空等）
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> handleIllegalArgumentException(IllegalArgumentException e) {
        // 返回 400 错误码 + 具体的异常提示（如：用户名【zhangsan】已存在）
        return Result.error(400, e.getMessage());
    }

    // 第二步：捕获其他未预期的运行时异常（作为兜底）
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e) {
        // 线上环境可以隐藏具体异常信息，只返回通用提示；开发环境可以返回具体信息便于调试
        return Result.error(500, "服务器内部异常，请稍后再试");
        // 开发环境：return Result.error(500, "服务器内部异常：" + e.getMessage());
    }

    // 第三步：捕获所有异常（终极兜底，可选）
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        return Result.error(500, "服务器繁忙，请稍后再试");
    }
}