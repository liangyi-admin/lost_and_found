package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author wsen
 * @Date 2021/5/9 10:28
 * @Version 1.0
 */
@Data
public class ReturnInfoVO {
    @ApiModelProperty("归还人id")
    private String userId;

    @ApiModelProperty("失物id")
    private String lostId;

    @ApiModelProperty("手机号码")
    private String userPhone;

    @ApiModelProperty("验证码")
    private String code;

}
