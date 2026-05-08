package com.nosakiforsoyo.server.model.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleDTOVO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import com.nosakiforsoyo.server.model.dto.ArticleQueryDTO;

import java.util.List;
import java.util.Map;

public interface ArticleService {

    Page<ArticleHomeDTO> listArticleHome(ArticleQueryDTO articleQueryDTO);

    Map<String,List<ArticleHomeDTO>> getArticleArchive();

    ArticleDTO getArticleById(Long id);

    List<ArticleHomeDTO> listTopArticle();

    boolean CreateArticle(ArticleDTO articleDTO);

    boolean UpdateArticle(Long id, ArticleDTO articleDTO);

    boolean DeleteArticle(Long id);

    boolean ToBeTop(Long id, Integer isTop);


    ArticleDTOVO getArticleDetail(Long id);
}
