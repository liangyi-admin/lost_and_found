package org.example.lost.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.lost.entity.Image;
import org.springframework.stereotype.Repository;

/**
 * @Author hxy
 * @Date 2021/3/25 8:47
 * @Version 1.0
 */
@Mapper
@Repository
public interface ImageMapper {
    int insert(Image image);
}
