package com.djamware.blog.blog_app.service.impl;

import com.djamware.blog.blog_app.model.Post;
import com.djamware.blog.blog_app.repository.PostRepository;
import com.djamware.blog.blog_app.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllBlogs() {
        return postRepository.findAll();
    }

    @Override
    public Post getBlogById(Long id) {
        return postRepository.findById(id).orElse(null);
    }

    @Override
    public void updateBlog(Post post) {
        postRepository.save(post);  // save = update
    }

    @Override
    public void deleteBlog(Long id) {
        postRepository.deleteById(id);
    }

    @Override
    public Post addBlog(Post post) {
        return postRepository.save(post);
    }
}
