package com.example.userservice.service;

import com.example.userservice.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public UserService() {

        users.add(
            new User(1L, "Sucharitha", "sucharitha@example.com")
        );

        users.add(
            new User(2L, "charitha", "charitha@example.com")
        );

        users.add(
            new User(3L, "sai", "sai@example.com")
        );
    }

    public User getUserById(Long id) {

        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}