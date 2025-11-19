package com.djamware.blog.blog_app.controller;

import com.djamware.blog.blog_app.model.Post;
import com.djamware.blog.blog_app.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/publisher")
public class PublisherPostController {

    @Autowired
    private PostService postService;

    // Show add post page
    @GetMapping("/add-post")
    public String showAddPostForm(Model model) {
        model.addAttribute("post", new Post());
        return "publisher/add-post";
    }

    // Save post
    @PostMapping("/save-post")
    public String savePost(@ModelAttribute Post post,
                           @RequestParam("file") MultipartFile file) {
        postService.save(post, file);
        return "publisher/add-post"; // redirect back to add post page
    }
}
