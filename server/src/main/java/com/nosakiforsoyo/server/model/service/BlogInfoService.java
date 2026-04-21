package com.nosakiforsoyo.server.model.service;

import com.nosakiforsoyo.server.model.domain.BlogInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nosakiforsoyo.server.model.dto.BlogInfoDTO;

/**
* @author 27928
* @description 针对表【t_blog_info(博客配置信息表)】的数据库操作Service
* @createDate 2026-04-13 20:46:23
*/
public interface BlogInfoService {
    BlogInfoDTO getBlogInfoDTO();
}
