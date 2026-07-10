package com.proje.blog.service.impl;

import com.proje.blog.model.Post;
import com.proje.blog.repository.PostRepository;
import com.proje.blog.service.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements IPostService {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public Post savePost(Post post) {
        Post saved = postRepository.save(post);
        return postRepository.findById(saved.getId())
                .orElseThrow(() -> new RuntimeException("Post not found after saving"));
    }

    @Override
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }
}
