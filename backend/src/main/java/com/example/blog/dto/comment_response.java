package com.example.blog.dto;

import java.time.Instant;

public class CommentResponse {
  public Long id;
  public String content;
  public Instant createdAt;
  public Long authorId;
  public String authorUsername;
}
