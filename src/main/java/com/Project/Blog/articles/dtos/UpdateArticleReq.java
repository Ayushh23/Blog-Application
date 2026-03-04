package com.Project.Blog.articles.dtos;


import jakarta.annotation.Nullable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

@Data
@Setter(AccessLevel.NONE)
public class UpdateArticleReq {


    @Nullable
    private String title;
    @Nullable
    private String subtitle;
    @Nullable
    private String body;
}
