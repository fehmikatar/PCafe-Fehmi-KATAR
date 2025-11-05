package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Article;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Article;

import java.util.List;

public interface IArticleService {
    Article addArticle(Article a);
    List<Article> saveArticle(List<Article> articles);
    Article selectArticleByIDwithGet(long idArticle);
    Article selectArticleByIDwithOrElse(long idArticle);
    List<Article> selectAllArticles();
    void deleteArticle(Article article);
    void deleteAllArticle();
    void deleteArticleByID(long idArticle);
    long countingArticles();
    boolean verifArticleById(long idArticle);
}
