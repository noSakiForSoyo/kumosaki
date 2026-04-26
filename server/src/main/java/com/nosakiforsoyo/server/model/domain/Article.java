package com.nosakiforsoyo.server.model.domain;

import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;

import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Repository;

/**
 * 文章表
 */
@Getter
@Setter
@Repository
@TableName(value = "t_article")
public class Article {
    /**
     * 文章ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 作者ID
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 文章标题
     */
    @TableField(value = "article_title")
    private String articleTitle;

    /**
     * 文章内容（Markdown）
     */
    @TableField(value = "article_content")
    private String articleContent;

    /**
     * 文章摘要
     */
    @TableField(value = "article_summary")
    private String articleSummary;

    /**
     * 封面图
     */
    @TableField(value = "article_cover")
    private String articleCover;

    /**
     * 分类ID
     */
    @TableField(value = "category_id")
    private Long categoryId;

    /**
     * 是否置顶（1是 0否）
     */
    @TableField(value = "is_top")
    private Integer isTop;

    /**
     * 状态（1已发布 2草稿）
     */
    @TableField(value = "`status`")
    private Byte status;

    /**
     * 浏览量
     */
    @TableField(value = "views")
    private Integer views;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 逻辑删除
     */
    @TableField(value = "is_deleted")
    @TableLogic
    private Boolean isDeleted;
    /**
     *
     */
    @TableField(exist = false)
    private String categoriesName;

    public ArticleDTO getArticleDTO() {
        ArticleDTO dto =  new ArticleDTO();
        dto.setArticleTitle(articleTitle);
        dto.setArticleContent(articleContent);
        dto.setArticleCover(articleCover);
        dto.setId(id);
        dto.setIsTop(isTop);
        dto.setViews(views);
        dto.setCategoryName(categoriesName);
        dto.setCreateTime(createTime);
        dto.setUpdateTime(updateTime);
        return dto;
    }
}