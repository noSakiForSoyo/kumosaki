package com.nosakiforsoyo.server.model.dto;

import lombok.Data;

@Data
public class ArticleDTOVO {
    private ArticleDTO article;
    private ArticleDTO prevArticle;
    private ArticleDTO nextArticle;
}
