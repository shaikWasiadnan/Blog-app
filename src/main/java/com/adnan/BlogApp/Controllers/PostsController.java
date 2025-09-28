package com.adnan.BlogApp.Controllers;

import com.adnan.BlogApp.DTO.AddPost;
import com.adnan.BlogApp.DTO.CommentsDto;
import com.adnan.BlogApp.DTO.DashboardDto;
import com.adnan.BlogApp.DTO.GetPost;
import com.adnan.BlogApp.Entities.CommentsEntity;
import com.adnan.BlogApp.Entities.PostsEntity;
import com.adnan.BlogApp.Service.CommentsService;
import com.adnan.BlogApp.Service.PostsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class PostsController {
    @Autowired
    private HttpSession session;
    @Autowired
    private PostsService postsService;
    @Autowired
    private CommentsService commentsService;

    @GetMapping("/dashboard")
    public String getDashBoard(Model model){
        DashboardDto dto=new DashboardDto();
        Integer id = (Integer)session.getAttribute("userId");
        List<PostsEntity> posts = postsService.getAllPosts(id);
        model.addAttribute("dto",dto);
        model.addAttribute("posts",posts);
        return"dashboard";
    }
    @GetMapping("/add-post")
    public String addPost(Model model){
        AddPost addPost =new AddPost();
        model.addAttribute("post",addPost);
        return "newPost";
    }
    @PostMapping("/add-post")
    public String newPost(@ModelAttribute("post") AddPost addPost,Model model){
         boolean status = postsService.addPost(addPost);
         if(status){
             return "redirect:/dashboard";
         }
         else{
             model.addAttribute("error","Something wrong happened");
             return "newPost";
         }
    }
    @GetMapping("/post/{id}")
    public String getPostById(@PathVariable("id") Integer id,Model model){
        GetPost post = new GetPost();
        PostsEntity entity = postsService.getPost(id);
        post.setPostId(id);
        post.setTitle(entity.getTitle());
        post.setContent(entity.getContent());
        post.setDescription(entity.getDescription());
        post.setCreatedOn(entity.getCreatedOn());

        List<CommentsEntity> comments = commentsService.getCommentsForPost(id);
        CommentsDto newComment = new CommentsDto();
        newComment.setPostId(id);
        model.addAttribute("post",post);
        model.addAttribute("comments",comments);
        model.addAttribute("newComment",newComment);
        return "getPost";

    }
    @GetMapping("/post/edit/{id}")
    public String editPost(@PathVariable Integer id,Model model){
        PostsEntity post = postsService.getPost(id);
        model.addAttribute("post",post);
        return "getPost";
    }


}
