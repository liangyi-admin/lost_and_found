package org.example.lost.entity.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author wsen
 * @Date 2021/5/29 15:35
 * @Version 1.0
 */
@Data
public class TodayDTO {

    @ApiModelProperty(name = "当天发布寻物启事数")
    private Integer lostNum;

    @ApiModelProperty(name = "当天发布失物招领数")
    private Integer foundNum;

    @ApiModelProperty(name = "当前存在发布寻物启事数")
    private Integer currentLostNum;

    @ApiModelProperty(name = "当前存在发布失物招领数")
    private Integer currentFoundNum;

    @ApiModelProperty(name = "总共发布寻物启事数")
    private Integer lostSum;

    @ApiModelProperty(name = "总共发布失物招领数")
    private Integer foundSum;
}
