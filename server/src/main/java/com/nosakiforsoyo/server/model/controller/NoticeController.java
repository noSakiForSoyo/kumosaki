package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.Notice;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notice")
public class NoticeController {
    @Autowired
    private NoticeService noticeService;
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/insert")
    public Result<String> insert(@RequestBody Notice notice) {
        Notice not = noticeService.createNotice(notice);
        return Result.ok("公告发布成功");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get")
    public Result<List<Notice>> getAll() {
        return Result.ok(noticeService.list());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody Notice notice) {
        notice.setId(id);
        noticeService.updateById(notice);
        return Result.ok("公告修改成功");
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        noticeService.removeById(id);
        return Result.ok("公告删除成功");
    }
}
