package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Article;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Article.IArticleService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Article")
@Tag(name = "Article", description = "Opérations liées aux articles du café")

public class ArticeRestController {

    private IArticleService articleService;

    @GetMapping("getAllArticle")
    public List<Article> getAll(){
        return articleService.selectAllArticles();
    }

    @PostMapping("addArticle")
    public Article addArticle(@RequestBody Article ar){
        return articleService.addArticle(ar);
    }

    @GetMapping("selectByID")
    public Article findByID(@RequestParam long idArticle){
        return articleService.selectArticleByIDwithGet(idArticle);
    }

    @GetMapping ("selectByID2/{id}")
    public Article findByID2(@PathVariable long idArticle){
        return articleService.selectArticleByIDwithOrElse(idArticle);
    }

    @PostMapping("saveArticle")
    public Article save(@RequestBody Article ar){
        return articleService.addArticle(ar);
    }

    @GetMapping("selectall")
    public List<Article> selectAll(){
        return articleService.selectAllArticles();
    }

    @DeleteMapping("deleteArticle")
    public void delete(@RequestParam Article ar){
        articleService.deleteArticle(ar);
    }

    @DeleteMapping("deleteAll")
    public void deleteAll(){
        articleService.deleteAllArticle();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam Long idArticle){
        articleService.deleteArticleByID(idArticle);
    }

    @GetMapping("count")
    public long count(){
        return articleService.countingArticles();
    }

    @GetMapping("verifyArticle")
    public boolean verifyArticle(@RequestParam long idArticle){
        return articleService.verifArticleById(idArticle);
    }




}
