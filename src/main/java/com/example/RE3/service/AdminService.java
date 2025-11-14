package com.example.RE3.service;

import com.example.RE3.model.User;
import com.example.RE3.model.status.UserStatus;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AdminService{
    ResponseEntity<List<User>> getAllUser();

    ResponseEntity<String> getUserApproval(long id);

    ResponseEntity<?> getUserReject(long users);

    List<User> getPendingUsers();

    List<User> getApproveUser();

    List<User> getRejectUser();

    ResponseEntity<String> getPropertyApproval(long id);

    ResponseEntity<?> getPropertyRejected(long id);
}
