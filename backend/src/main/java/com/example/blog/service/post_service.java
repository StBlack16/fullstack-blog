package com.example.blog.service;

import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.model.Comment;
import com.example.blog.repository.PostRepository;
import com.example.blog.repository.UserRepository;
import com.example.blog.repository.CommentRepository;
import com.example.blog.dto.*;
import com.example.blog.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;
import java.util.List;

@Service
@Transactional
public class PostService {
  private final PostRepository postRepo;
  private final UserRepository userRepo;
  private final CommentRepository commentRepo;

  public PostService(PostRepository postRepo, UserRepository userRepo, CommentRepository commentRepo){
    this.postRepo = postRepo;
    this.userRepo = userRepo;
    this.commentRepo = commentRepo;
  }

  public List<PostResponse> listAll(){
    return postRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
  }

  public PostResponse findById(Long id){
    Post p = postRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    return toResponse(p);
  }

  public PostResponse create(PostRequest req){
    User u = userRepo.findById(req.authorId).orElseThrow(() -> new ResourceNotFoundException("Author not found"));
    Post p = new Post();
    p.setTitle(req.title);
    p.setContent(req.content);
    p.setAuthor(u);
    Post saved = postRepo.save(p);
    return toResponse(saved);
  }

  public PostResponse update(Long id, PostRequest req){
    Post p = postRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    p.setTitle(req.title != null ? req.title : p.getTitle());
    p.setContent(req.content != null ? req.content : p.getContent());
    p.setUpdatedAt(java.time.Instant.now());
    Post saved = postRepo.save(p);
    return toResponse(saved);
  }

  public void delete(Long id){
    Post p = postRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
    postRepo.delete(p);
  }

  private PostResponse toResponse(Post p){
    PostResponse r = new PostResponse();
    r.id = p.getId();
    r.title = p.getTitle();
    r.content = p.getContent();
    r.createdAt = p.getCreatedAt();
    r.updatedAt = p.getUpdatedAt();
    if (p.getAuthor() != null) {
      r.authorId = p.getAuthor().getId();
      r.authorUsername = p.getAuthor().getUsername();
    }
    List<CommentResponse> comments = commentRepo.findByPostId(p.getId()).stream().map(c -> {
      CommentResponse cr = new CommentResponse();
      cr.id = c.getId();
      cr.content = c.getContent();
      cr.createdAt = c.getCreatedAt();
      if (c.getAuthor()!=null) {
        cr.authorId = c.getAuthor().getId();
        cr.authorUsername = c.getAuthor().getUsername();
      }
      return cr;
    }).collect(Collectors.toList());
    r.comments = comments;
    return r;
  }
}
