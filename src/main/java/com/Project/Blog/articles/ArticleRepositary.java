package com.Project.Blog.articles;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepositary extends JpaRepository<ArticleEntity,Long> {
    ArticleEntity findBySlug(String slug);
}
