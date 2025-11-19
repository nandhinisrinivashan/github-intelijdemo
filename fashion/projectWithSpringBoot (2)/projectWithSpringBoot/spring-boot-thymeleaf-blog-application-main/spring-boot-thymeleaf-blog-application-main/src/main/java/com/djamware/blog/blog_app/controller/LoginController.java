package com.djamware.blog.blog_app.controller;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    // Login choice page (root of templates)
    @GetMapping("/login")
    public String loginChoicePage() {
        return "login-choice"; // points to login-choice.html
    }

    // Admin login page (admin folder)
    @GetMapping("/login/admin")
    public String adminLoginPage() {
        return "admin/login"; // points to templates/admin/login.html
    }

    // Publisher login page (publisher folder)
    @GetMapping("/login/publisher")
    public String publisherLoginPage() {
        return "publisher/login"; // points to templates/publisher/login.html
    }
}
