package com.djamware.blog.blog_app.service;

import com.djamware.blog.blog_app.model.Post;
import java.util.List;

public interface BlogService {

    List<Post> getAllBlogs();

    Post getBlogById(Long id);

    void updateBlog(Post post);

    void deleteBlog(Long id);

    Post addBlog(Post post);
}
