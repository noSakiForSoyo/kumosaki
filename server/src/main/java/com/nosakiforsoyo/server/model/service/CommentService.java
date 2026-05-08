package com.nosakiforsoyo.server.model.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nosakiforsoyo.server.model.domain.Comment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_comment(评论表)】的数据库操作Service
* @createDate 2026-04-13 21:33:28
*/

public interface CommentService extends IService<Comment> {
    IPage<Comment> getCommentByArticleId(Long articleId, int page, int size);

    List<Comment> getCommentTree(Long articleId);

    Comment addComment(Comment comment);
    List<Comment> getChildCommentByParentId(Long parentId);

    Boolean removeComment(Long id,Long userId);
}
