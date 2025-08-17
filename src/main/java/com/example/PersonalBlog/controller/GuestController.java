package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.Post;
import com.example.PersonalBlog.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class GuestController {

    private PostService postService;

    public GuestController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/")
    public String homePage(Model model){
        List<Post> posts = postService.getAllPosts();
        model.addAttribute("posts",posts);
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/posts/{postId}")
    public String articlePage(@PathVariable int postId, Model model){
        Post post = postService.getPostById(postId);
        model.addAttribute("post", post);
        return "post";
    }

}
