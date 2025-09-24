package com.example.blog.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String username;

  @Column(nullable = false, unique = true)
  private String email;

  // No password handling for this simple demo
  // Relations
  @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
  private List<Post> posts;

  @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
  private List<Comment> comments;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id){ this.id = id; }
  public String getUsername(){ return username; }
  public void setUsername(String username){ this.username = username; }
  public String getEmail(){ return email; }
  public void setEmail(String email){ this.email = email; }
  public List<Post> getPosts(){ return posts; }
  public void setPosts(List<Post> posts){ this.posts = posts; }
  public List<Comment> getComments(){ return comments; }
  public void setComments(List<Comment> comments){ this.comments = comments; }
}