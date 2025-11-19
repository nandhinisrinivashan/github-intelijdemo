package com.djamware.blog.blog_app.service;

import com.djamware.blog.blog_app.model.Post;
import com.djamware.blog.blog_app.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    private final String uploadDir = "uploads/";

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Post post, MultipartFile file) {

        try {
            if (!file.isEmpty()) {
                String fileName = file.getOriginalFilename();
                String uploadDir = "uploads/";

                Path uploadPath = Paths.get(uploadDir);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                InputStream inputStream = file.getInputStream();
                Path filePath = uploadPath.resolve(fileName);

                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

                post.setImagePath("/uploads/" + fileName);
            }

            postRepository.save(post);

        } catch (Exception e) {
            throw new RuntimeException("Error saving post with image", e);
        }
    }


    @Override
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
}
