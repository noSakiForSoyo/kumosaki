package com.nosakiforsoyo.server.model.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nosakiforsoyo.server.model.domain.Notice;
import com.nosakiforsoyo.server.model.service.NoticeService;
import com.nosakiforsoyo.server.model.mapper.NoticeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 27928
* @description 针对表【t_notice(公告表)】的数据库操作Service实现
* @createDate 2026-04-13 21:33:28
*/
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice>
    implements NoticeService{

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public Notice createNotice(Notice notice){
        boolean success = this.save(notice);
        if(!success){
            throw new RuntimeException("公告添加失败");
        }
        return notice;
    }
    @Override
    public Notice updateNotice(Notice notice){
        boolean success = this.updateById(notice);
        if(!success){
            throw new RuntimeException("公告修改失败");
        }
        return notice;
    }
    @Override
    public Boolean deleteNotice(Notice notice){
        boolean success = this.removeById(notice.getId());
        if(!success){
            throw new RuntimeException("公告删除失败");
        }
        return true;
    }

}




