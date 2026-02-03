package org.example.myspringboot.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

/**
 * 用户实体类（适配 MyBatis-Plus，带参数校验）
 */
@TableName("user")
@Data
public class User {
    // 1. 主键注解：指定自增策略（和数据库主键自增配置对应）
    @TableId(type = IdType.AUTO)
    // 2. 校验注解：更新/删除时，ID不能为空且为正整数（分组校验）
    @NotNull(message = "用户ID不能为空", groups = UpdateGroup.class)
    @Positive(message = "用户ID必须为正整数", groups = UpdateGroup.class)
    private Integer id;

    // 3. 校验注解：用户名不能为空（新增/更新都需要校验，不指定分组）
    @NotBlank(message = "用户名不能为空")
    private String userName;

    // 4. 校验注解：新增时密码不能为空（仅新增分组校验）
    @NotBlank(message = "密码不能为空", groups = AddGroup.class)
    private String password;

    // 5. 校验注解：年龄必须为正整数（可选，允许为空，不指定分组）
    @Positive(message = "年龄必须为正整数")
    private Integer age;

    private Integer sex;
    private String email;
    private String phone;
    private String address;
    private String createTime;
    private Integer status;

    // 6. 逻辑删除注解：0=未删除，1=已删除（适配 MyBatis-Plus 自带逻辑删除）
    @TableLogic(value = "0", delval = "1")
    private Integer deleted;

    private String birthday;

    // 7. 定义校验分组接口（区分 新增/更新 场景，内部接口即可）
    public interface AddGroup {}
    public interface UpdateGroup {}
}