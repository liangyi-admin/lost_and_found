package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author wsen
 * @Date 2021/4/7 15:21
 * @Version 1.0
 */
@Data
public class UserLoginVO {

    @ApiModelProperty("用户名")
    private String username;

    @ApiModelProperty("密码")
    private String password;
}
