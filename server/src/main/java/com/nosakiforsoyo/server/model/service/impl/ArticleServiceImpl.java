package com.nosakiforsoyo.server.model.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nosakiforsoyo.server.model.domain.Article;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleDTOVO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import com.nosakiforsoyo.server.model.dto.ArticleQueryDTO;
import com.nosakiforsoyo.server.model.mapper.ArticleMapper;
import com.nosakiforsoyo.server.model.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    public Map<String,List<ArticleHomeDTO>> getArticleArchive(){
        List<ArticleHomeDTO> list = articleMapper.selectArticleForArchive();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return list.stream().collect(Collectors.groupingBy(a
                ->a.getCreateTime().format(formatter), LinkedHashMap::new,Collectors.toList()
                ));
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
        article.setCategoryId(articleDTO.getCategoryId());
        article.setIsTop(articleDTO.getIsTop()!=null?articleDTO.getIsTop():0);
        article.setUserId(1L);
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
            article.setCategoryId(articleDTO.getCategoryId());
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
    @Override
    public ArticleDTOVO getArticleDetail(Long id){
        ArticleDTOVO articleDTOVO =  new ArticleDTOVO();
        Article article = articleMapper.selectOne(
                new LambdaQueryWrapper<Article>()
                        .eq(Article::getId,id)
                        .eq(Article::getIsDeleted,0)
                        .eq(Article::getStatus,1)
        );
        if(article==null){
            return null;
        }
        ArticleDTO articleDTO = article.getArticleDTO();
        articleDTOVO.setArticle(articleDTO);
        Article prev = articleMapper.selectOne(
                new LambdaQueryWrapper<Article>()
                        .lt(Article::getId,id)
                        .eq(Article::getIsDeleted,0)
                        .eq(Article::getStatus,1)
                        .orderByDesc(Article::getId)
                        .last("limit 1")
        );
        if(prev!=null){
            articleDTOVO.setPrevArticle(prev.getArticleDTO());
        }
        Article next = articleMapper.selectOne(
                new LambdaQueryWrapper<Article>()
                        .gt(Article::getId,id)
                        .eq(Article::getIsDeleted,0)
                        .eq(Article::getStatus,1)
                        .orderByAsc(Article::getId)
                        .last("limit 1")
        );
        if(next!=null){
            articleDTOVO.setNextArticle(next.getArticleDTO());
        }
        return articleDTOVO;
    }
}
