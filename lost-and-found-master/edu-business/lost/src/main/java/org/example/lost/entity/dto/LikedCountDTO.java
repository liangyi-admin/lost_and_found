package org.example.lost.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author hxy
 * @Date 2021/3/18 8:08
 * @Version 1.0
 */
@Data
@AllArgsConstructor
public class LikedCountDTO {
    private String likedUserId;
    private int likedCount;
}
