package com.example.blog.service;

import com.example.blog.model.User;
import com.example.blog.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private final UserRepository userRepo;
  public UserService(UserRepository userRepo){ this.userRepo = userRepo; }

  public User createIfNotExist(String username, String email){
    return userRepo.findByUsername(username).orElseGet(() -> {
      User u = new User();
      u.setUsername(username);
      u.setEmail(email);
      return userRepo.save(u);
    });
  }
}
