package com.proje.blog.controller;

import com.proje.blog.model.Post;
import com.proje.blog.service.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rest/api/posts")
public class PostController {

    @Autowired
    private IPostService postService;

    @GetMapping(path = "/list")
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @PostMapping(path = "/create")
    public Post createPost(@RequestBody Post post) {
        return postService.savePost(post);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        postService.deletePost(id);
    }

}
