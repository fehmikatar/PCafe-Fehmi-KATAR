package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Article;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Article;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.ArticleRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ArticleService implements IArticleService {

    private ArticleRepository articleRepository;


    @Override
    public Article addArticle(Article a) {
        Article article = articleRepository.save(a);
        return article;
    }

    @Override
    public List<Article> saveArticle(List<Article> articles) {
        List<Article> Listarticle = articleRepository.saveAll(articles);
        return Listarticle;
    }

    @Override
    public Article selectArticleByIDwithGet(long idArticle) {
        Article article = articleRepository.findById(idArticle).get();
        return article;
    }

    @Override
    public Article selectArticleByIDwithOrElse(long idArticle) {
       Article articleTest = Article.builder().
               idArticle(0L).nomArticle("aaaa").prixArticle(000).build();

       Article article = articleRepository.findById(idArticle).orElse(articleTest);
        return article;
    }

    @Override
    public List<Article> selectAllArticles() {
        List<Article> articles = articleRepository.findAll();
        return articles;
    }

    @Override
    public void deleteArticle(Article article) {
        articleRepository.delete(article);

    }

    @Override
    public void deleteAllArticle() {
        articleRepository.deleteAll();

    }

    @Override
    public void deleteArticleByID(long idArticle) {
        articleRepository.deleteById(idArticle);

    }

    @Override
    public long countingArticles() {
        articleRepository.count();
        return 0;
    }

    @Override
    public boolean verifArticleById(long idArticle) {
        articleRepository.existsById(idArticle);
        return false;
    }
}
