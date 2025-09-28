package com.adnan.BlogApp.Repositories;

import com.adnan.BlogApp.Entities.CommentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepo extends JpaRepository<CommentsEntity,Integer> {
    public List<CommentsEntity> findByPost_PostId(Integer id);
    public List<CommentsEntity> findByPost_User_UserId(Integer id);
}
