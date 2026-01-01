package org.example.lost.service.impl;

import org.example.lost.entity.Comment;
import org.example.lost.mapper.CommentMapper;
import org.example.lost.mapper.FoundMapper;
import org.example.lost.mapper.LostMapper;
import org.example.lost.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @Author wsen
 * @Date 2021/5/27 20:20
 * @Version 1.0
 */
@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    CommentMapper commentMapper;

    @Autowired
    FoundMapper foundMapper;

    @Autowired
    LostMapper lostMapper;

    @Override
    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public int addComment(Comment comment) {
        comment.setCommentId(UUID.randomUUID().toString().replace("-",""));
        comment.setCreateTime(new Date());
        int result = commentMapper.insert(comment);
        int num=0;
        if(comment.getFlag() == 0){
            num = lostMapper.updateCommentNum(comment.getGoodId());
        }else{
            num = foundMapper.updateCommentNum(comment.getGoodId());
        }
        if(result == 1 && num == 1){
            return result;
        }
        return 0;
    }

    @Override
    public List<Comment> getList(String goodId) {

        return commentMapper.selectList(goodId);
    }
}
