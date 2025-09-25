package com.example.blog.service;

import com.example.blog.model.Comment;
import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.repository.CommentRepository;
import com.example.blog.repository.PostRepository;
import com.example.blog.repository.UserRepository;
import com.example.blog.dto.CommentRequest;
import com.example.blog.dto.CommentResponse;
import com.example.blog.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommentService {
  private final CommentRepository commentRepo;
  private final PostRepository postRepo;
  private final UserRepository userRepo;

  public CommentService(CommentRepository commentRepo, PostRepository postRepo, UserRepository userRepo){
    this.commentRepo = commentRepo;
    this.postRepo = postRepo;
    this.userRepo = userRepo;
  }

  public CommentResponse create(CommentRequest req){
    Post p = postRepo.findById(req.postId).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    User u = userRepo.findById(req.authorId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    Comment c = new Comment();
    c.setContent(req.content);
    c.setPost(p);
    c.setAuthor(u);
    Comment saved = commentRepo.save(c);
    CommentResponse r = new CommentResponse();
    r.id = saved.getId();
    r.content = saved.getContent();
    r.createdAt = saved.getCreatedAt();
    r.authorId = u.getId();
    r.authorUsername = u.getUsername();
    return r;
  }

  public void delete(Long id){
    Comment c = commentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
    commentRepo.delete(c);
  }
}
