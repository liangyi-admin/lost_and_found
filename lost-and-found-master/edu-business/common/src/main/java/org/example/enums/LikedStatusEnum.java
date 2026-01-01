package org.example.enums;

import lombok.Getter;

/**
 * @Author hxy
 * @Date 2021/3/18 8:14
 * @Version 1.0
 */
@Getter
public enum LikedStatusEnum {
    LIKE(1, "点赞"),
    UNLIKE(0, "取消点赞/未点赞"),
    ;

    private Integer code;

    private String msg;

    LikedStatusEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
