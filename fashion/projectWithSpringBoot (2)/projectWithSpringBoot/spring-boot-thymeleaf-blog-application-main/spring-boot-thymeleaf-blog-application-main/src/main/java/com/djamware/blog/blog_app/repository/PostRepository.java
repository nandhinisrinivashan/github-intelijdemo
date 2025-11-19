

package com.djamware.blog.blog_app.repository;

import com.djamware.blog.blog_app.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

    // 🔥 Add this method here
    Page<Post> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
