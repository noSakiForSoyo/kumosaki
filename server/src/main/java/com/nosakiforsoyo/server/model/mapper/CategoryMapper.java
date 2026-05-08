package com.nosakiforsoyo.server.model.mapper;

import com.nosakiforsoyo.server.model.domain.Category;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;

import java.util.List;

/**
* @author 27928
* @description 针对表【t_category(分类表)】的数据库操作Mapper
* @createDate 2026-04-13 21:33:28
* @Entity com.nosakiforsoyo.server.model.domain.Category
*/

public interface CategoryMapper extends BaseMapper<Category> {

    List<Category> selectCategoryList();

    List<Category> selectCategoryCount();

    List<ArticleHomeDTO> selectByCategoryId(Long categoryId);
}




