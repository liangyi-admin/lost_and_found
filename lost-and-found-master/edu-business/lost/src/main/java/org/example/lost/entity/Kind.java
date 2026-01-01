package org.example.lost.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class Kind {
    @ApiModelProperty("物品类别id")
    private String kindId;

    @ApiModelProperty("物品类别名称")
    private String kindName;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;


}