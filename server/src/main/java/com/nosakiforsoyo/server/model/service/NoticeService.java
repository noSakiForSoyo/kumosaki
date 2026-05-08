package com.nosakiforsoyo.server.model.service;

import com.nosakiforsoyo.server.model.domain.Notice;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 27928
* @description 针对表【t_notice(公告表)】的数据库操作Service
* @createDate 2026-04-13 21:33:28
*/
public interface NoticeService extends IService<Notice> {

    Notice createNotice(Notice notice);

    Notice updateNotice(Notice notice);

    Boolean deleteNotice(Notice notice);
}
