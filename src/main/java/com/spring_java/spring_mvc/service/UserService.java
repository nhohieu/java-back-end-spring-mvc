package com.spring_java.spring_mvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring_java.spring_mvc.domain.User;
import com.spring_java.spring_mvc.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository useRepository;

    public UserService(UserRepository useRepository) {
        this.useRepository = useRepository;
    }

    public String handleHello() {
        return "hello from controller";
    }

    public List<User> getAllUser() {
        return this.useRepository.findAll();
    }

    public List<User> getAllUserByEmail(String email) {
        return this.useRepository.findAll();
    }

    public User handleSaveUser(User user) {
        return this.useRepository.save(user);

    }
}
