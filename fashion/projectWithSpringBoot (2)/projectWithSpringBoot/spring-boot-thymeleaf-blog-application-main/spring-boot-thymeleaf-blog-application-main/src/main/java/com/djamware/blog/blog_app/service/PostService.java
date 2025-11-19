package com.djamware.blog.blog_app.service;

import com.djamware.blog.blog_app.model.Post;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface PostService {

    List<Post> getAllPosts();

    Post getPostById(Long id);

    void save(Post post, MultipartFile File);

    void deletePost(Long id);
}
