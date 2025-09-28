package com.adnan.BlogApp.Service;

import com.adnan.BlogApp.DTO.AddPost;
import com.adnan.BlogApp.Entities.PostsEntity;
import com.adnan.BlogApp.Entities.UserEntity;
import com.adnan.BlogApp.Repositories.PostRepo;
import com.adnan.BlogApp.Repositories.UserRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PostsServiceImpl implements PostsService{
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private HttpSession session;
    @Override
    public List<PostsEntity> getAllPosts(Integer id) {
         List<PostsEntity> list = postRepo.findByUser_UserId(id);
         return list;

    }

    @Override
    public boolean addPost(AddPost post) {
        PostsEntity entity;
        if(post.getPostId() != null){
            entity = postRepo.findById(post.getPostId()).orElseThrow();
        }
        else{
            entity = new PostsEntity();
            entity.setCreatedOn(LocalDate.now());
        }

        entity.setTitle(post.getTitle());
        entity.setDescription(post.getDescription());
        entity.setContent(post.getContent());
        Integer id = (Integer)session.getAttribute("userId");
        UserEntity entity1=new UserEntity();
        entity1.setUserId(id);
        entity.setUser(entity1);
        entity.setModifiedOn(LocalDate.now());
        postRepo.save(entity);
        return true;
    }

    @Override
    public List<PostsEntity> everyPost() {
        return postRepo.findAll();
    }
    public PostsEntity getPost(Integer id){
        Optional<PostsEntity> entity = postRepo.findById(id);
        if(entity.isPresent()){
            PostsEntity post = entity.get();
            return post;
        }
        else{
            return null;
        }
    }


}
