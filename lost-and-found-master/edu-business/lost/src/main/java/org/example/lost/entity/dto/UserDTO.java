package org.example.lost.entity.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户的返回信息
 * @Author hxy
 * @Date 2021/3/28 16:16
 * @Version 1.0
 */
@Data
public class UserDTO {
    @ApiModelProperty("用户id")
    private String userId;

    @ApiModelProperty("用户昵称")
    private String userNick;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("学号")
    private String stuNum;

    @ApiModelProperty("密码")
    private String userPwd;

    @ApiModelProperty("联系方式")
    private String userPhone;

    @ApiModelProperty("微信号")
    private String wechatId;

    @ApiModelProperty("身份证号码")
    private String numId;
}
