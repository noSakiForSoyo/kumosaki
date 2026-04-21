package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.dto.BlogInfoDTO;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.BlogInfoService;
import jakarta.servlet.ServletException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/blog")
public class BlogInfoController {
    @Autowired
    private BlogInfoService blogInfoService;
    @GetMapping("/info")
    public Result<BlogInfoDTO> info() throws ServletException, IOException {
        try {
            BlogInfoDTO blogInfoDTO = blogInfoService.getBlogInfoDTO();
            return Result.ok(blogInfoDTO);
        }catch (Exception e){
            return Result.fail("获取博客个人信息失败");
        }
    }

}
