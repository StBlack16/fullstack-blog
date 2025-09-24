package com.example.blog.service;

import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.repository.PostRepository;
import com.example.blog.repository.UserRepository;
import com.example.blog.repository.CommentRepository;
import com.example.blog.dto.PostRequest;
import com.example.blog.dto.PostResponse;
import com.example.blog.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PostServiceTest {

  private PostRepository postRepo;
  private UserRepository userRepo;
  private CommentRepository commentRepo;
  private PostService postService;

  @BeforeEach
  void setUp() {
    postRepo = mock(PostRepository.class);
    userRepo = mock(UserRepository.class);
    commentRepo = mock(CommentRepository.class);
    postService = new PostService(postRepo, userRepo, commentRepo);
  }

  @Test
  void createPost_success() {
    User user = new User();
    user.setId(1L);
    user.setUsername("testuser");

    PostRequest req = new PostRequest();
    req.title = "Test Title";
    req.content = "Test Content";
    req.authorId = 1L;

    when(userRepo.findById(1L)).thenReturn(Optional.of(user));
    when(postRepo.save(Mockito.any(Post.class))).thenAnswer(i -> {
      Post p = i.getArgument(0);
      p.setId(1L);
      return p;
    });

    PostResponse res = postService.create(req);

    assertNotNull(res);
    assertEquals("Test Title", res.title);
    assertEquals(1L, res.authorId);
    verify(postRepo, times(1)).save(any(Post.class));
  }

  @Test
  void createPost_authorNotFound() {
    PostRequest req = new PostRequest();
    req.title = "X";
    req.content = "Y";
    req.authorId = 99L;

    when(userRepo.findById(99L)).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> postService.create(req));
  }

  @Test
  void findById_postExists() {
    Post post = new Post();
    post.setId(42L);
    post.setTitle("Hello");

    when(postRepo.findById(42L)).thenReturn(Optional.of(post));

    PostResponse res = postService.findById(42L);

    assertEquals(42L, res.id);
    assertEquals("Hello", res.title);
  }

  @Test
  void findById_notFound() {
    when(postRepo.findById(123L)).thenReturn(Optional.empty());
    assertThrows(ResourceNotFoundException.class, () -> postService.findById(123L));
  }

  @Test
  void listAll_returnsResponses() {
    Post p = new Post();
    p.setId(1L);
    p.setTitle("T");

    when(postRepo.findAll()).thenReturn(List.of(p));

    var list = postService.listAll();

    assertEquals(1, list.size());
    assertEquals("T", list.get(0).title);
  }
}