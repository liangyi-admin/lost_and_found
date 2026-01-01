package org.example.lost.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class KindDTO {
    @ApiModelProperty("物品类别id")
    private String kindId;

    @ApiModelProperty("物品类别名称")
    private String kindName;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
}
