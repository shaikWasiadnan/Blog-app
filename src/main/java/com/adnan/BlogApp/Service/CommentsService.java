package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.CommentsDto;
import com.adnan.BlogApp.Entities.CommentsEntity;

import java.util.List;

public interface CommentsService {
    public boolean addComment(CommentsDto dto);
    public List<CommentsEntity> getCommentsForPost(Integer postId);
    public List<CommentsEntity> getAllCommentsOfUser(Integer userId);
}
