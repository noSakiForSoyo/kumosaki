package com.nosakiforsoyo.server.model.service.impl;

import com.nosakiforsoyo.server.model.domain.BlogInfo;
import com.nosakiforsoyo.server.model.dto.BlogInfoDTO;
import com.nosakiforsoyo.server.model.dto.NoticeDTO;
import com.nosakiforsoyo.server.model.service.BlogInfoService;
import com.nosakiforsoyo.server.model.mapper.BlogInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_blog_info(博客配置信息表)】的数据库操作Service实现
* @createDate 2026-04-13 20:46:23
*/
@Service
public class BlogInfoServiceImpl
    implements BlogInfoService{

    @Autowired
    private BlogInfoMapper blogInfoMapper;

    @Override
    public BlogInfoDTO getBlogInfoDTO() {
        BlogInfo blogInfo =blogInfoMapper.selectById(1L);
        if(blogInfo==null){
            return BlogInfoDTO.builder()
                    .nickname("Auroral")
                    .intro("欢迎来到我的个人博客")
                    .commentCount(0)
                    .categoryCount(0)
                    .contentCount(0)
                    .build();
        }
        Integer contentCount=blogInfoMapper.getContentCount();
        Integer commentCount=blogInfoMapper.getCommentCount();
        Integer categoryCount=blogInfoMapper.getCategoryCount();

        List<NoticeDTO> noticeDTOList=blogInfoMapper.getNoticeDTO();
        return BlogInfoDTO.builder()
                .nickname(blogInfo.getNickname())
                .avatar(blogInfo.getAvatar())
                .intro(blogInfo.getIntro())
                .contentCount(contentCount)
                .commentCount(commentCount)
                .categoryCount(categoryCount)
                .noticeDTOList(noticeDTOList)
                .build();
    }
}




