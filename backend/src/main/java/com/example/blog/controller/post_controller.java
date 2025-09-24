package com.example.blog.controller;

import com.example.blog.service.PostService;
import com.example.blog.service.UserService;
import com.example.blog.dto.PostRequest;
import com.example.blog.dto.PostResponse;
import com.example.blog.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "${cors.allowed-origins}")
public class PostController {
  private final PostService postService;
  private final UserService userService;

  public PostController(PostService postService, UserService userService){
    this.postService = postService;
    this.userService = userService;
  }

  @GetMapping
  public List<PostResponse> list(){ return postService.listAll(); }

  @GetMapping("{id}")
  public PostResponse get(@PathVariable Long id){ return postService.findById(id); }

  @PostMapping
  public ResponseEntity<PostResponse> create(@RequestBody PostRequest req){
    // convenience: create author if missing
    if (req.authorId == null) {
      User u = userService.createIfNotExist("demo", "demo@example.com");
      req.authorId = u.getId();
    }
    PostResponse r = postService.create(req);
    return ResponseEntity.created(URI.create("/api/posts/" + r.id)).body(r);
  }

  @PutMapping("{id}")
  public PostResponse update(@PathVariable Long id, @RequestBody PostRequest req) {
    return postService.update(id, req);
  }

  @DeleteMapping("{id}")
  public ResponseEntity<?> delete(@PathVariable Long id){
    postService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
