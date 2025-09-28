package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.CommentsDto;
import com.adnan.BlogApp.Entities.CommentsEntity;
import com.adnan.BlogApp.Entities.PostsEntity;
import com.adnan.BlogApp.Repositories.CommentRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentsServiceImpl implements CommentsService{
    @Autowired
    private CommentRepo commentRepo;

    @Override
    public boolean addComment(CommentsDto dto) {
        CommentsEntity entity = new CommentsEntity();
        BeanUtils.copyProperties(dto,entity);
        PostsEntity post  = new PostsEntity();
        post.setPostId(dto.getPostId());
        entity.setPost(post);
        commentRepo.save(entity);
        return true;
    }

    @Override
    public List<CommentsEntity> getCommentsForPost(Integer postId) {
        List<CommentsEntity> comments = commentRepo.findByPost_PostId(postId);
        return comments;
    }

    @Override
    public List<CommentsEntity> getAllCommentsOfUser(Integer userId) {
        List<CommentsEntity> comments = commentRepo.findByPost_User_UserId(userId);
        return comments;
    }

}
