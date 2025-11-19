package com.djamware.blog.blog_app.controller;

import com.djamware.blog.blog_app.model.Post;
import com.djamware.blog.blog_app.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
public class PostController {

    @Autowired
    private PostService postService;

    // Show Add Post Page
    @GetMapping("/add-post")
    public String showAddPostForm(Model model) {
        model.addAttribute("post", new Post());
        return "admin/add-post";
    }

    // Save new post with image
    @PostMapping("/add-post")
    public String addPost(@ModelAttribute Post post,
                          @RequestParam("file") MultipartFile file) {
        postService.save(post, file);
        return "redirect:/admin/posts";
    }

    // View all posts
    @GetMapping("/posts")
    public String viewPosts(Model model) {
        model.addAttribute("posts", postService.getAllPosts());
        return "admin/view-posts";
    }

    // Show Edit Post Page
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Post post = postService.getPostById(id);
        if (post == null) {
            return "redirect:/admin/posts";
        }
        model.addAttribute("post", post);
        return "admin/edit-post";
    }

    // Update Post
    @PostMapping("/update")
    public String updatePost(@ModelAttribute Post post,
                             @RequestParam(value = "file", required = false) MultipartFile file) {
        // Fetch existing post
        Post existingPost = postService.getPostById(post.getId());
        if (existingPost == null) {
            return "redirect:/admin/posts";
        }

        // Preserve old image if no new file uploaded
        if (file == null || file.isEmpty()) {
            post.setImagePath(existingPost.getImagePath());
        }

        postService.save(post, file);
        return "redirect:/admin/posts";
    }

    // Delete Post
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/admin/posts";
    }
}