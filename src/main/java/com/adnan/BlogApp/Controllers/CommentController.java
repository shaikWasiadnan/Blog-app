package com.adnan.BlogApp.Controllers;

import com.adnan.BlogApp.DTO.CommentsDto;
import com.adnan.BlogApp.Entities.CommentsEntity;
import com.adnan.BlogApp.Service.CommentsService;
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
public class CommentController {
    @Autowired
    private CommentsService commentsService;
    @Autowired
    private HttpSession session;
    @PostMapping("/post/{id}/comment")
    public String addComment(@PathVariable("id") Integer id,
                             @ModelAttribute("newComment") CommentsDto commentsDto) {
        commentsDto.setPostId(id); // set FK
        commentsService.addComment(commentsDto);
        return "redirect:/post/" + id;
    }
    @GetMapping("/getComments")
    public String getComments(Model model){
        Integer id = (Integer)session.getAttribute("userId");
        List<CommentsEntity> comments = commentsService.getAllCommentsOfUser(id);
        model.addAttribute("comments",comments);
        return "getComments";
    }




}
