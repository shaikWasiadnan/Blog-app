package com.adnan.BlogApp.Repositories;

import com.adnan.BlogApp.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {
    public UserEntity findByEmailAndPassword(String email,String password);
}
