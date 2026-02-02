package org.example.myspringboot.common;

/**
 * 全局响应码枚举
 */
public enum ResultCode {
    // 成功
    SUCCESS(200, "操作成功"),
    // 参数错误
    PARAM_INVALID(400, "参数非法"),
    // 未授权
    UNAUTHORIZED(401, "未登录或登录已过期"),
    // 权限不足
    FORBIDDEN(403, "没有操作权限"),
    // 资源不存在
    NOT_FOUND(404, "请求资源不存在"),
    // 服务器内部异常
    SERVER_ERROR(500, "服务器内部异常，请稍后再试");

    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    // getter 方法
    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}