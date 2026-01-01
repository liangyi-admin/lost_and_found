package org.example.lost.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author hxy
 * @Date 2021/3/18 8:07
 * @Version 1.0
 */
@Data
@AllArgsConstructor
public class UserLike {
    private String likedUserId;
    private String likedPostId;
    private int like;
}
