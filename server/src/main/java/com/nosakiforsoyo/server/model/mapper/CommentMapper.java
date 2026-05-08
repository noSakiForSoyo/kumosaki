package com.nosakiforsoyo.server.model.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nosakiforsoyo.server.model.domain.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 27928
 * @description 针对表【t_comment(评论表)】的数据库操作Mapper
 * @createDate 2026-04-13 21:33:28
 * @Entity com.nosakiforsoyo.server.model.domain.Comment
 */
@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
    IPage<Comment> findRootComment(IPage<Comment> page, @Param("articleId") Long articleId);

    List<Comment> findChildComment( @Param("commentId") Long commentId);

    Comment selectByCommentId(Long id);

    List<Comment> selectByArticleId(Long articleId);
}




