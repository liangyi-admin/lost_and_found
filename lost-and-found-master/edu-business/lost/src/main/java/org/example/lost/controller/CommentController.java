package org.example.lost.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.example.domain.PageInfoDTO;
import org.example.domain.Result;
import org.example.lost.entity.Comment;
import org.example.lost.entity.FoundInfo;
import org.example.lost.entity.vo.LostInfoVO;
import org.example.lost.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * @Author wsen
 * @Date 2021/5/27 20:19
 * @Version 1.0
 */
@RestController
@RequestMapping("/core")
@Api(tags = "评论管理")
public class CommentController {
    @Autowired
    CommentService commentService;

    @PostMapping(value = "/comment")
    @ApiOperation("发布评论")
    public Result<String> addComment(@RequestBody @Valid Comment comment){
        int result = commentService.addComment(comment);
        if(result==1){
            return Result.success("发布评论成功");
        }
        return Result.fail("发布评论失败");
    }

    @GetMapping(value = "/comments/{goodId}")
    @ApiOperation("列表查询评论")
    public Result<List<Comment>> getList(@PathVariable(name = "goodId") @ApiParam(name = "goodId",value = "物品id") String goodId){
        List<Comment> list = commentService.getList(goodId);
        if(list != null){
            return Result.success(list);
        }
        return Result.fail(null);
    }


}
