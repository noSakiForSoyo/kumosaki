package com.nosakiforsoyo.server.model.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nosakiforsoyo.server.model.domain.Article;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    List<ArticleHomeDTO> selectTopArticles(@Param("limit")Integer limit);

    List<ArticleHomeDTO> selectArticleHomeList(Page<ArticleHomeDTO> page,
                                               @Param("categoryId") Long categoryId,
                                               @Param("keyword") String keyword);
    String selectArticleContent();

    void increaseViews(Long id);

    ArticleDTO selectArticleDTOById(@Param("id")Long id);

    List<ArticleHomeDTO> selectArticleForArchive();
}