package com.example.blog.config;

import com.example.blog.model.User;
import com.example.blog.model.Post;
import com.example.blog.repository.UserRepository;
import com.example.blog.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
  private final UserRepository userRepo;
  private final PostRepository postRepo;

  public DataSeeder(UserRepository userRepo, PostRepository postRepo){
    this.userRepo = userRepo;
    this.postRepo = postRepo;
  }

  @Override
  public void run(String... args) throws Exception {
    if (userRepo.count() == 0) {
      User u = new User();
      u.setUsername("demo");
      u.setEmail("demo@example.com");
      userRepo.save(u);

      Post p = new Post();
      p.setTitle("Welcome to the Demo Blog");
      p.setContent("This is a sample post seeded for development.");
      p.setAuthor(u);
      postRepo.save(p);
    }
  }
}
