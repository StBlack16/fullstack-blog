package com.example.blog.dto;

import java.time.Instant;
import java.util.List;
import com.example.blog.dto.CommentResponse;

public class PostResponse {
  public Long id;
  public String title;
  public String content;
  public Instant createdAt;
  public Instant updatedAt;
  public Long authorId;
  public String authorUsername;
  public List<CommentResponse> comments;
}
