package com.nosakiforsoyo.server.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ArticleQueryDTO {
    private Integer currentPage=1;
    private Integer pageSize=10;
    private Long categoryId;
    private String KeyWord;
    private Integer status;

}
