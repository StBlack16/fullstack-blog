package com.example.blog.controller;

import com.example.blog.dto.CommentRequest;
import com.example.blog.dto.CommentResponse;
import com.example.blog.service.CommentService;
import com.example.blog.service.UserService;
import com.example.blog.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.net.URI;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "${cors.allowed-origins}")
public class CommentController {
  private final CommentService commentService;
  private final UserService userService;
  public CommentController(CommentService commentService, UserService userService){
    this.commentService = commentService;
    this.userService = userService;
  }

  @PostMapping
  public ResponseEntity<CommentResponse> create(@RequestBody CommentRequest req){
    if (req.authorId == null) {
      User u = userService.createIfNotExist("commenter","commenter@example.com");
      req.authorId = u.getId();
    }
    CommentResponse r = commentService.create(req);
    return ResponseEntity.created(URI.create("/api/comments/" + r.id)).body(r);
  }

  @DeleteMapping("{id}")
  public ResponseEntity<?> delete(@PathVariable Long id){
    commentService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
