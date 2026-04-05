package com.app.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.app.model.User;
import com.app.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo){
        this.repo = repo;
    }

    public User create(User user){
        return repo.save(user);
    }

    public List<User> getAll(){
        return repo.findAll();
    }
    public User findByUsername(String username){
        return repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}