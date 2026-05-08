package com.nosakiforsoyo.server.model.mapper;

import com.nosakiforsoyo.server.model.domain.BlogInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nosakiforsoyo.server.model.dto.NoticeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_blog_info(博客配置信息表)】的数据库操作Mapper
* @createDate 2026-04-13 20:46:23
* @Entity com.nosakiforsoyo.server.model.domain.BlogInfo
*/
@Mapper
public interface BlogInfoMapper extends BaseMapper<BlogInfo> {

    Integer getContentCount();

    Integer getCategoryCount();

    List<NoticeDTO> getNoticeDTO();

    Integer getCommentCount();
}




