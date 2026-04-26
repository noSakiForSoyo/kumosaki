package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.Category;
import com.nosakiforsoyo.server.model.mapper.CategoryMapper;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryMapper categoryMapper;

    @GetMapping("/get")
    public Result<List<Category>> getCategory(){
        List<Category> categoryList = categoryMapper.selcetCategoryList();
        return Result.ok(categoryList);
    }
}
