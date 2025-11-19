package com.djamware.blog.blog_app.controller;

import com.djamware.blog.blog_app.model.Post;
import com.djamware.blog.blog_app.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class BlogController {

    @GetMapping("/")   // Keep this as the root
    public String viewHomePage(Model model) {
        // your code here
        return "index"; // your index.html template
    }
}
