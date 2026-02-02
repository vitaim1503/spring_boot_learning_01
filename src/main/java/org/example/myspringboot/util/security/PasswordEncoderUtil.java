package org.example.myspringboot.util.security;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;


/**
 * 密码加密工具类 (BCrypt 算法)
 */
@Component
public class PasswordEncoderUtil {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * 加密明文密码
     * @param rawPassword 明文密码
     * @return 加密后密码
     */
    public String encodePassword(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * 检验密码是否匹配
     * @param rawPassword 明文密码
     * @param encodedPassword 数据库中存储的加密密码
     * @return true = 匹配 , false = 不匹配
     */
    public boolean matchPassword(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}
