package com.nosakiforsoyo.server.model.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nosakiforsoyo.server.model.domain.Comment;
import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.CommentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @GetMapping("/article/{articleId}")
    public Result<IPage<Comment>> getRootCommentByArticleId(@PathVariable("articleId") Long articleId,
                                                     @RequestParam(defaultValue = "1") int page,
                                                     @RequestParam(defaultValue = "10") int size){
       IPage<Comment> page1 = commentService.getCommentByArticleId(articleId,page,size);

       return Result.ok(page1);
    }
    @GetMapping("/tree/{articleId}")
    public Result<List<Comment>> getTreeCommentByArticleId(@PathVariable("articleId") Long articleId){
        List<Comment> comments = commentService.getCommentTree(articleId);
        return Result.ok(comments);
    }
    @PostMapping("/insert")
    public Result<Comment> insertComment(@RequestBody Comment comment, HttpServletRequest request){
        User user = (User) request.getAttribute("user");

        if(user == null){
            return Result.fail("请先登录");
        }
        comment.setUserId(user.getId());
        comment.setAvatar(user.getUserAvatar());
        comment.setUsername(user.getName());
        Comment comment1 = commentService.addComment(comment);
        System.out.println(comment1);
        System.out.println(user);
        return Result.ok(comment1);
    }
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteComment(@PathVariable Long id, HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        if (user == null) {
            return Result.fail(401, "请先登录");
        }
        boolean success = commentService.removeComment(id, user.getId());
        if (success) {
            return Result.ok("删除成功");
        } else {
            return Result.fail("无权删除或评论不存在");
        }
    }
}
