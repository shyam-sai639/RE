package com.example.RE3.service;

import com.example.RE3.model.LoginRequest;
import com.example.RE3.model.Property;
import com.example.RE3.model.Transaction;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<Transaction> getTransactions(long id);

    List<Property> getProperty(long id);

    ResponseEntity<String> getEditDetails(String edit, long id, LoginRequest loginRequest, String edit_detail);
}
