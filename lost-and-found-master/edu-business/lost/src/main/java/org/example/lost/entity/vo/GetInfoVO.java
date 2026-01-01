package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 认领物品的信息
 * @Author wsen
 * @Date 2021/5/9 10:59
 * @Version 1.0
 */
@Data
public class GetInfoVO {
    @ApiModelProperty("认领人id")
    private String userId;

    @ApiModelProperty("拾物id")
    private String foundId;

    @ApiModelProperty("手机号码")
    private String userPhone;

    @ApiModelProperty("验证码")
    private String code;
}
