package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.example.domain.PageVO;

/**
 * 用户信息类
 * @Author hxy
 * @Date 2021/3/21 22:18
 * @Version 1.0
 */
@Data
public class UserInfoVO extends PageVO {
    @ApiModelProperty("用户名")
    private String userName;
}
