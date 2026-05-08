package com.nosakiforsoyo.server.model.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nosakiforsoyo.server.model.domain.Category;
import com.nosakiforsoyo.server.model.service.CategoryService;
import com.nosakiforsoyo.server.model.mapper.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 27928
* @description 针对表【t_category(分类表)】的数据库操作Service实现
* @createDate 2026-04-13 21:33:28
*/
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService{

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public boolean CreateCategory(Category category){
        boolean success = this.save(category);
        if(!success){
            throw  new RuntimeException("分类新建失败");
        }
        return true;
    }
}




