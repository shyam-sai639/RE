package com.example.RE3.service;

import com.example.RE3.model.LoginRequest;
import com.example.RE3.model.Property;
import com.example.RE3.model.Transaction;
import com.example.RE3.model.User;
import com.example.RE3.repository.PropertyRepository;
import com.example.RE3.repository.TransactionsRepository;
import com.example.RE3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private TransactionsRepository transactionsRepository;
    @Autowired
    private PropertyRepository propertyRepository;
    @Autowired
    private UserRepository userRepository;
    @Override
    public List<Transaction> getTransactions(long id) {
       return transactionsRepository.findAllByUserId(id);
    }

    @Override
    public List<Property> getProperty(long id) {
        return propertyRepository.findAllById(id);
    }

    @Override
    public ResponseEntity<String> getEditDetails(String edit, long id, LoginRequest loginRequest, String editDetail) {
        Optional<User> userOptional = userRepository.findById(id);
        Optional<User> userLogin = userRepository.findByEmail(loginRequest.getEmail());

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        if (userLogin.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid login credentials");
        }

        User user = userOptional.get();
        User userLog = userLogin.get();

        // Always compare strings using .equals(), not '=='
        if (edit.equals("email")) {
            if (user.getPassword().equals(userLog.getPassword())) {
                user.setEmail(editDetail);
                userRepository.save(user);
                return ResponseEntity.ok("User's email has changed to: " + user.getEmail());
            }
        } else if (edit.equals("name")) {
            if (user.getPassword().equals(userLog.getPassword())) {
                user.setName(editDetail);
                userRepository.save(user);
                return ResponseEntity.ok("User's name has changed to: " + user.getName());
            }
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid edit request");
    }

}
