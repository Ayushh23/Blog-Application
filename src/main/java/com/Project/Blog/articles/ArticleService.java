package com.Project.Blog.articles;

import com.Project.Blog.articles.dtos.CreateArticleReq;
import com.Project.Blog.articles.dtos.UpdateArticleReq;
import com.Project.Blog.users.UserEntity;
import com.Project.Blog.users.UserRepositary;
import com.Project.Blog.users.UsersService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {


    private ArticleRepositary articleRepositary;
    private UserRepositary userRepositary;

    public ArticleService(ArticleRepositary articleRepositary,  UserRepositary userRepositary) {
        this.articleRepositary = articleRepositary;
        this.userRepositary=userRepositary;

    }


    public List<ArticleEntity> getall() {
        return articleRepositary.findAll();
    }

    public ArticleEntity getBySlug(String slug)throws Exception {
        ArticleEntity article= articleRepositary.findBySlug(slug);
        if (article==null){
            throw new ArticleNotFoundException(slug);
    }
    return article;
    }


    public ArticleEntity createArticle(CreateArticleReq req, Long authorId) throws UsersService.UserNotFoundException {

        UserEntity author= userRepositary.findById(authorId).orElseThrow(()-> new UsersService.UserNotFoundException(authorId));

      return articleRepositary.save(ArticleEntity.
              builder().
              title(req.getTitle()).
              //TODO create a proper slugification function
              slug(req.getTitle().toLowerCase().replaceAll("\\s+","-")).
              subtitle(req.getSubtitle()).
              authorId(author).
              body(req.getBody()).build());
    }

    public  ArticleEntity updateArticle(UpdateArticleReq req , Long articleId)throws Exception{
      ArticleEntity article = articleRepositary.findById(articleId).orElseThrow(()-> new ArticleNotFoundException(articleId));
        if (req.getTitle()!=null){
            article.setTitle(req.getTitle());
            article.setSlug(req.getTitle().toLowerCase().replaceAll("\\s+","-"));
        }
        if(req.getBody()!=null){
            article.setBody(req.getBody());
        }
        if (req.getSubtitle()!=null){
            article.setSubtitle(req.getSubtitle());
        }

        return articleRepositary.save(article);


    }

    static class ArticleNotFoundException extends Exception {
        public ArticleNotFoundException(String slug) {
            super("Article related to this "+slug+ " not found");
        }public ArticleNotFoundException(Long articleId) {
            super("Article related to this id : "+articleId+ " not found");
        }
    }
}