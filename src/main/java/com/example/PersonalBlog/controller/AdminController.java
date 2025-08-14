package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.service.PostService;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@EnableWebSecurity
public class AdminController {

    private final PostService postService;

    public AdminController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model){
        return "admin";
    }

    @GetMapping("/edit/{editId}")
    public String editPost(@PathVariable int editId, Model model){
        return "edit";
    }

    @GetMapping("/new")
    public String newPost(Model model){
        return "new";
    }
}
