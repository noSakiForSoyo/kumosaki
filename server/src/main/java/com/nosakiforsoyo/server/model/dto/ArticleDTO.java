package com.nosakiforsoyo.server.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArticleDTO {
    private Long id;
    private String articleTitle;
    private String articleContent;
    private String articleCover;
    private String categoryName;
    private Long categoryId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer views;
    private Integer isTop;
}
