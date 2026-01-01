package org.example.lost.service;

import org.example.lost.entity.Comment;

import java.util.List;

/**
 * @Author wsen
 * @Date 2021/5/27 20:20
 * @Version 1.0
 */
public interface CommentService {
    int addComment(Comment comment);

    List<Comment> getList(String goodId);
}
