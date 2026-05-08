package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.Category;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import com.nosakiforsoyo.server.model.mapper.CategoryMapper;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private CategoryService categoryService;
    @GetMapping("/get")
    public Result<List<Category>> getCategory(){
        List<Category> categoryList = categoryMapper.selectCategoryList();
        return Result.ok(categoryList);
    }
    @GetMapping("/with-count")
    public Result<List<Category>> getCategoryWithCount(){
        return Result.ok(categoryMapper.selectCategoryCount());
    }

    @GetMapping("/get/{categoryId}")
    public Result<List<ArticleHomeDTO>> getCategoryById(@PathVariable("categoryId") Long categoryId){
        List<ArticleHomeDTO> categoryList = categoryMapper.selectByCategoryId(categoryId);
        return Result.ok(categoryList);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/insert")
    public Result<String> insert(@RequestBody Category category){
        categoryService.CreateCategory(category);
        return Result.ok("分类添加成功");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public Result<String> update(@PathVariable("id") Long id, @RequestBody Category category) {
        category.setId(id);
        categoryService.updateById(category);
        return Result.ok("分类更新成功");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        categoryService.removeById(id);
        return Result.ok("分类删除成功");
    }
}
