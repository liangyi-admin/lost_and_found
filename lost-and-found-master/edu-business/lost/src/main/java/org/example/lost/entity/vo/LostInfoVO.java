package org.example.lost.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.example.domain.PageVO;

import java.util.Date;
import java.util.List;

/**
 *
 * 搜索物品的条件
 * @Author hxy
 * @Date 2021/3/15 22:42
 * @Version 1.0
 */
@Data
public class LostInfoVO extends PageVO {
    @ApiModelProperty("关键词")
    private String keyWord;

    @ApiModelProperty("物品分类id")
    private String kindId;

    @ApiModelProperty("审核状态")
    private Integer checkStatus;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date beginTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;
}
