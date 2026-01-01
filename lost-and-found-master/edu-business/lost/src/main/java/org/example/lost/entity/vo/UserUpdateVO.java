package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author hxy
 * @Date 2021/3/29 15:44
 * @Version 1.0
 */
@Data
public class UserUpdateVO {
    @ApiModelProperty("用户id")
    private String userId;


    @ApiModelProperty("旧密码")
    private String OldUserPwd;

    @ApiModelProperty("新密码")
    private String NewUserPwd;

}
