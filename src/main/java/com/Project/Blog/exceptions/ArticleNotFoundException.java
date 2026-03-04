package com.Project.Blog.exceptions;

public class ArticleNotFoundException extends RuntimeException {
    public ArticleNotFoundException(String slug) {
        super("Article related to slug: " + slug + " not found");
    }

    public ArticleNotFoundException(Long articleId) {
        super("Article related to id: " + articleId + " not found");
    }
}
