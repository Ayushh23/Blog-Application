package com.Project.Blog.exceptions;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String username) {
        super("User " + username + " does not exist");
    }

    public UserNotFoundException(Long userId) {
        super("User with id: " + userId + " does not exist");
    }
}
