package com.example.userservice.service;

import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User create(User user) {
        return repository.save(user);
    }

    public User getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public User update(Long id, User user) {
        User existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setFullName(user.getFullName());
        existing.setEmail(user.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
