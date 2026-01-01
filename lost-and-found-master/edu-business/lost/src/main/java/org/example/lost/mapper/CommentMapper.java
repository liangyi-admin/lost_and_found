package org.example.lost.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.lost.entity.Comment;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Author wsen
 * @Date 2021/5/27 20:21
 * @Version 1.0
 */
@Mapper
@Repository
public interface CommentMapper {
    int insert(Comment comment);

    List<Comment> selectList(String goodId);
}
