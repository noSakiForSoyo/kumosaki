package com.nosakiforsoyo.server.model.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nosakiforsoyo.server.model.domain.Article;
import com.nosakiforsoyo.server.model.domain.Comment;
import com.nosakiforsoyo.server.model.service.CommentService;
import com.nosakiforsoyo.server.model.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_comment(评论表)】的数据库操作Service实现
* @createDate 2026-04-13 21:33:28
*/
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment>
    implements CommentService{

    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private Article article;

    @Override
    public IPage<Comment> getCommentByArticleId(Long articleId, int page, int size) {
        Page<Comment> pageParam = new Page<>(page, size);
        return commentMapper.findRootComment(pageParam, articleId);
    }
    @Override
    public List<Comment> getCommentTree(Long articleId){
        IPage<Comment> pageParam = new Page<>(1,1000);
        IPage<Comment> page = commentMapper.findRootComment(pageParam, articleId);
        return page.getRecords();
    }

    @Override
    public Comment addComment(Comment comment) {
        comment.setContent(cleanHtml(comment.getContent()));
        boolean success = this.save(comment);
        if(!success){
            throw new RuntimeException("评论保存失败");
        }
        System.out.println("这里应该没问题吧"+comment);
        Comment lastComment = commentMapper.selectByCommentId(comment.getId());
        System.out.println("那这里呢"+lastComment);
        return lastComment;
    }
    @Override
    public List<Comment> getChildCommentByParentId(Long parentId){
        return commentMapper.findChildComment(parentId);
    }
    @Override
    public Boolean removeComment(Long commentId, Long userId) {
        // 逻辑删除，同时校验 userId
        UpdateWrapper<Comment> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", commentId)
                .eq("user_id", userId)
                .set("is_deleted", 1);
        return update(wrapper);
    }
    private String cleanHtml(String input) {
        if (input == null) return "";
        return input.replaceAll("<script.*?>.*?</script>", "")
                .replaceAll("<", "&lt;")
                .replaceAll(">", "&gt;");
    }
}




