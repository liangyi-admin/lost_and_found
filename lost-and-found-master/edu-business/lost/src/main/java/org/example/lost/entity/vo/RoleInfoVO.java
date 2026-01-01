package org.example.lost.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class RoleInfoVO {
    @ApiModelProperty("角色名")
    private String roleName;

    @ApiModelProperty("用户id")
    private String userId;
}
