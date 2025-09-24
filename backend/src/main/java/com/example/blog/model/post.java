package com.example.blog.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "posts")
public class Post {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Lob
  @Column(nullable = false)
  private String content;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  private Instant updatedAt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "author_id")
  private User author;

  @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
  private List<Comment> comments;

  // getters/setters
  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public String getContent(){ return content; }
  public void setContent(String content){ this.content = content; }
  public Instant getCreatedAt(){ return createdAt; }
  public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
  public Instant getUpdatedAt(){ return updatedAt; }
  public void setUpdatedAt(Instant updatedAt){ this.updatedAt = updatedAt; }
  public User getAuthor(){ return author; }
  public void setAuthor(User author){ this.author = author; }
  public List<Comment> getComments(){ return comments; }
  public void setComments(List<Comment> comments){ this.comments = comments; }
}