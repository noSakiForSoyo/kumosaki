package com.nosakiforsoyo.server.model.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nosakiforsoyo.server.model.domain.Article;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import com.nosakiforsoyo.server.model.dto.ArticleQueryDTO;
import com.nosakiforsoyo.server.model.mapper.ArticleMapper;
import com.nosakiforsoyo.server.model.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper,Article> implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;


    @Override
    public Page<ArticleHomeDTO> listArticleHome(ArticleQueryDTO articleQueryDTO) {
        Page<ArticleHomeDTO> page = new Page<>(articleQueryDTO.getCurrentPage(),articleQueryDTO.getPageSize());
        List<ArticleHomeDTO> list = articleMapper.selectArticleHomeList(
                page,
                articleQueryDTO.getCategoryId(),
                articleQueryDTO.getKeyWord()
        );
        page.setRecords(list);
        return page;
    }

    @Override
    public ArticleDTO getArticleById(Long id) {

        ArticleDTO dto = articleMapper.selectArticleDTOById(id);
        if(dto!=null){
            articleMapper.increaseViews(id);
        }
        return dto;
    }

    @Override
    public List<ArticleHomeDTO> listTopArticle() {
        return articleMapper.selectTopArticles(5);
    }

    @Override
    public boolean CreateArticle(ArticleDTO articleDTO) {
        Article article = new Article();
        article.setArticleContent(articleDTO.getArticleContent());
        article.setArticleTitle(articleDTO.getArticleTitle());
        article.setArticleCover(articleDTO.getArticleCover());
        article.setCategoriesName(articleDTO.getCategoryName());
        article.setIsTop(articleDTO.getIsTop()!=null?articleDTO.getIsTop():0);
        article.setStatus((byte) 1);
        return this.save(article);
    }

    @Override
    public boolean UpdateArticle(Long id, ArticleDTO articleDTO) {
        Article article = articleMapper.selectById(id);
        if(article!=null){
            article.setArticleContent(articleDTO.getArticleContent());
            article.setArticleTitle(articleDTO.getArticleTitle());
            article.setArticleCover(articleDTO.getArticleCover());
            article.setCategoriesName(articleDTO.getCategoryName());
            article.setIsTop(articleDTO.getIsTop()!=null?articleDTO.getIsTop():0);
        }
        return this.updateById(article);
    }

    @Override
    public boolean DeleteArticle(Long id) {
        return this.removeById(id);
    }

    @Override
    public boolean ToBeTop(Long id, Integer isTop) {
        Article article = articleMapper.selectById(id);
        if(article==null){
            return false;
        }
        article.setIsTop(isTop);
        return this.updateById(article);
    }
}
