package com.nosakiforsoyo.server.model.service;

import com.nosakiforsoyo.server.model.domain.Category;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_category(分类表)】的数据库操作Service
* @createDate 2026-04-13 21:33:28
*/
public interface CategoryService extends IService<Category> {
    boolean CreateCategory(Category category);
}
