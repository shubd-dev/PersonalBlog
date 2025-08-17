package com.example.PersonalBlog.controller;

import com.example.PersonalBlog.model.Post;
import com.example.PersonalBlog.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AdminController {

    private final PostService postService;

    public AdminController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model){
        List<Post> allPosts = postService.getAllPosts();
        model.addAttribute("posts", allPosts);
        return "admin";
    }

    @GetMapping("/edit/{editId}")
    public String editPost(@PathVariable int editId, Model model){
        Post post = postService.getPostById(editId);
        model.addAttribute("post", post);
        return "edit";
    }

    @PostMapping("/updatePost")
    public String updatePost(@ModelAttribute Post post, Model model) {
        postService.updatePost(post);
        model.addAttribute("message", "Post updated successfully!");
        return "message";
    }

    @GetMapping("/delete/{deleteId}")
    public String deletePost(@PathVariable int deleteId, Model model) {
        postService.deletePost(deleteId);
        model.addAttribute("message", "Post deleted successfully!");
        return "message";
    }

    @GetMapping("/new")
    public String newPostForm(Model model){
        model.addAttribute("post", new Post());
        return "new";
    }

    @PostMapping("/submitPost")
    public String submitPost(@ModelAttribute Post post,Model model){
        postService.savePostToFile(post);
        model.addAttribute("message" ,"Post created successfully!");
        return "message";
    }
}
