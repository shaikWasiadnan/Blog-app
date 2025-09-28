package com.adnan.BlogApp.Repositories;

import com.adnan.BlogApp.Entities.PostsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepo extends JpaRepository<PostsEntity,Integer> {

    public List<PostsEntity> findByUser_UserId(Integer id);
}
