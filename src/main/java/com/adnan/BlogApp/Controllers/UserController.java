package com.adnan.BlogApp.Controllers;

import com.adnan.BlogApp.DTO.SignUpDto;
import com.adnan.BlogApp.DTO.loginDto;
import com.adnan.BlogApp.Entities.PostsEntity;
import com.adnan.BlogApp.Service.PostsService;
import com.adnan.BlogApp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PostsService postsService;
    @GetMapping("/signUp")
    public String SignUp(Model model){
        SignUpDto dto = new SignUpDto();
        model.addAttribute("dto",dto);
        return "signUp";
    }
    @PostMapping("/signUp")
    public String postSignUp(@ModelAttribute("dto") SignUpDto dto, Model model){
        boolean status = userService.signUp(dto);
        if(status){
            model.addAttribute("success","Successfully created account");
        }
        else{
            model.addAttribute("error","Some problem has occured");
        }
        return "signUp";
    }
    @GetMapping("/login")
    public String login(Model model){
        loginDto dto = new loginDto();
        model.addAttribute("dto",dto);
        return "login";
    }
    @PostMapping("/login")
    public String postLogin(@ModelAttribute("dto") loginDto dto,Model model){
        boolean status = userService.login(dto);
        if(status){
            return "redirect:/dashboard";
        }
        else{
            model.addAttribute("error","login failed");
            return "login";
        }

    }

    @GetMapping("/")
    public String getIndex(Model model){
        List<PostsEntity> allPosts = postsService.everyPost();
        model.addAttribute("posts",allPosts);
        return "index";
    }
    @GetMapping("/logout")
    public String logout(){
        userService.logout();
        return "redirect:/";
    }


}
