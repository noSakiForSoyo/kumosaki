package com.nosakiforsoyo.server.model.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nosakiforsoyo.server.model.domain.Article;
import com.nosakiforsoyo.server.model.dto.ArticleDTO;
import com.nosakiforsoyo.server.model.dto.ArticleDTOVO;
import com.nosakiforsoyo.server.model.dto.ArticleHomeDTO;
import com.nosakiforsoyo.server.model.dto.ArticleQueryDTO;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.ArticleService;
import jakarta.servlet.ServletException;
import lombok.Builder;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    @Autowired
    private ArticleService articleService;
    @Autowired
    private Article article;

    /**
     * 首页检索
     * @param articleQueryDTO
     * @return
     */
    @GetMapping
    public Result<Page<ArticleHomeDTO>> getAllArticles(ArticleQueryDTO articleQueryDTO)  {
        Page<ArticleHomeDTO> page = articleService.listArticleHome(articleQueryDTO);
        return Result.ok(page);
    }

    /**
     * 置顶查询
     * @param articleQueryDTO
     * @return
     */
    @GetMapping("/top")
    public Result<List<ArticleHomeDTO>> getTopArticles(ArticleQueryDTO articleQueryDTO)  {
        List<ArticleHomeDTO> list = articleService.listTopArticle();
        return Result.ok(list);
    }

    /**
     * id查找
     * @param articleId
     * @return
     */
    @GetMapping("/{articleId}")
    public Result<ArticleDTOVO> getArticle(@PathVariable("articleId") Long articleId)  {
        ArticleDTOVO article =articleService.getArticleDetail(articleId);
        if (article == null) {
            return Result.fail("文章不存在");
        }
        return Result.ok(article);
    }

    /**
     * 文章查询
     * @return
     */
    @GetMapping("/search")
    public Result<Page<ArticleHomeDTO>> searchArticles(@RequestParam String keyword,
                                                   @RequestParam(defaultValue = "1") Integer current,
                                                   @RequestParam(defaultValue = "10")  Integer pageSize){
        ArticleQueryDTO articleQueryDTO = new ArticleQueryDTO();
        articleQueryDTO.setPageSize(pageSize);
        articleQueryDTO.setCurrentPage(current);
        articleQueryDTO.setKeyWord(keyword);
        Page<ArticleHomeDTO> page = articleService.listArticleHome(articleQueryDTO);
        return Result.ok(page);
    }

    /**
     * 文章创建
     * @param articleDTO
     * @return
     */
    @PostMapping("/create")
    public Result<String> createArticle(@RequestBody  ArticleDTO articleDTO) {
        boolean success = articleService.CreateArticle(articleDTO);
        return success? Result.ok("文章发布成功"):Result.fail("发布失败");
    }

    /**
     * 文章修改
     * @param articleDTO
     * @param id
     * @return
     */
    @PutMapping("/update/{id}")
    public Result<String> updateArticle(@RequestBody  ArticleDTO articleDTO,@PathVariable  Long id) {
        boolean success = articleService.UpdateArticle(id,articleDTO);
        return success? Result.ok("文章修改成功"): Result.fail("文章修改失败");
    }

    /**
     * 文章删除
     * @param id
     * @return
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteArticle(@PathVariable("id") Long id) {
        boolean success = articleService.DeleteArticle(id);
        return success? Result.ok("文章删除成功"):Result.fail("文章删除失败");
    }

    /**
     * 文章置顶
     * @param articleDTO
     * @return
     */
    @PutMapping("/top/to")
    public Result<String> topArticles(@RequestBody ArticleDTO articleDTO) {
        Long id = articleDTO.getId();
        Integer isTop = articleDTO.getIsTop();
        boolean success = articleService.ToBeTop(id,isTop);
        return success?Result.ok("文章置顶状态转化成功"):Result.fail("文章置顶状态转化失败");
    }
}
