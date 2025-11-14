package com.example.RE3.service;

import com.example.RE3.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface LoginService {
    ResponseEntity<String> registerUser(User user);

    Object loginUser(String email, String password);

    List<User> getAllUser();

    ResponseEntity<?> getSahith(long id);
}
