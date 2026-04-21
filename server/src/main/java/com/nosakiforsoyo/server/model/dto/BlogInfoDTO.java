package com.nosakiforsoyo.server.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BlogInfoDTO {
    /**
     * 头像地址
     */
    private String avatar;
    /**
     * 名字
     */
    private String nickname;
    /**
     * 自我介绍
     */
    private String intro;
    /**
     * 文章数
     */
    private Integer contentCount;
    /**
     * 回复数
     */
    private Integer commentCount;
    /**
     *分类数
     */
    private Integer categoryCount;
    /**
     * 公告组
     */
    private List<NoticeDTO> noticeDTOList;
}
