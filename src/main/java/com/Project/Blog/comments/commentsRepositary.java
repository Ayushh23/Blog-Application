package com.Project.Blog.comments;

import org.springframework.data.jpa.repository.JpaRepository;

public interface commentsRepositary extends JpaRepository<CommentEntity,Long> {
}
