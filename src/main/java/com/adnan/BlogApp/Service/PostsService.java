package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.AddPost;
import com.adnan.BlogApp.Entities.PostsEntity;

import java.util.List;

public interface PostsService {
    public List<PostsEntity> getAllPosts(Integer id);
    public boolean addPost(AddPost post);
    public List<PostsEntity> everyPost();
    public PostsEntity getPost(Integer id);

}
