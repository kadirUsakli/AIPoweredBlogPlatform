package com.proje.blog.service;

import com.proje.blog.model.Post;
import java.util.List;

public interface IPostService {
    List<Post> getAllPosts();
    Post savePost(Post post);
    void deletePost(Long id);
    Post getPostById(Long id);
}
