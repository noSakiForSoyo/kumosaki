package com.nosakiforsoyo.server.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArticleHomeDTO {
    private Long id;
    private Long userId;
    private Long views;
    private Integer isTop;
    private String articleTitle;
    private String articleSummary;
    private String articleCover;
    private String categoryName;
    private LocalDateTime createTime;



}
