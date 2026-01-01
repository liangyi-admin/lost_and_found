package org.example.lost.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Author wsen
 * @Date 2021/5/27 20:25
 * @Version 1.0
 */
@Data
public class Comment {
    /**
     * 评论id
     */
    @ApiModelProperty(name = "评论id")
    private String commentId;

    /**
     * 评论内容
     */
    @ApiModelProperty(name = "评论内容")
    private String content;

    /**
     * 评论者id
     */
    @ApiModelProperty(name = "评论者id")
    private String userId;

    /**
     * 寻物启事id或失物招领id
     */
    @ApiModelProperty(name = "寻物启事id或失物招领id")
    private String goodId;

    @ApiModelProperty(name = "标识，0为失物招领，1为寻物启事")
    private Integer flag;

    /**
     * 评论者名字
     */
    @ApiModelProperty(name = "评论者名字")
    private String userName;

    /**
     * 发布评论时间
     */
    @ApiModelProperty(name = "发布评论时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
}
