package org.example.lost.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author hxy
 * @Date 2021/3/27 21:36
 * @Version 1.0
 */
@Data
public class Image {
    @ApiModelProperty("图片id")
    private String imageId;


    @ApiModelProperty("图片位置")
    private String imageLocation;

    @ApiModelProperty("关联的物品")
    private String lostFoundId;
}
