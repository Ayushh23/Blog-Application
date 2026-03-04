package com.Project.Blog.users;


import com.Project.Blog.exceptions.UserNotFoundException;
import com.Project.Blog.users.dtos.CreateUserRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsersService {



    private final UserRepositary userRepositary;

    public UsersService(UserRepositary userRepositary){
        this.userRepositary=userRepositary;
    }



    public UserEntity createUser(CreateUserRequest req){
        UserEntity user=new UserEntity(req.getUsername(), req.getEmail());
        return userRepositary.save(user);
    }


    public Optional<UserEntity> getUser(String username){
        return  userRepositary.findByUsername(username);
    }
  public UserEntity getUser(Long userId)  {
        return userRepositary.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
    }


    public Optional<UserEntity> login(CreateUserRequest req) {
        Optional<UserEntity> user=userRepositary.findByUsername(req.getUsername());
        if (user==null){
            throw new UserNotFoundException(req.getUsername());
        }
        return user;
    }



}
