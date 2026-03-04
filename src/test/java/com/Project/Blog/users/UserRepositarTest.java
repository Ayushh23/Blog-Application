package com.Project.Blog.users;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Profile;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

@DataJpaTest
@ActiveProfiles("Test")
public class UserRepositarTest {

    @Autowired
    private UserRepositary userRepositary;

    @Test
    @Order(1)
     void CreateUser(){
        UserEntity user= new UserEntity();
        user.setUsername("ayushrajj");
        user.setEmail("ayush@gmail.com");
        userRepositary.save(user);
    }


    @Test
    @Order(2)
    void findUser(){
        UserEntity users= new UserEntity();
        users.setUsername("ayushrajj");
        users.setEmail("ayush@gmail.com");
        userRepositary.save(users);
        List<UserEntity> user = userRepositary.findAll();
        Assertions.assertEquals(1,user.size());

    }
}
