package com.example.RE3.controller;

import com.example.RE3.model.User;
import com.example.RE3.repository.UserRepository;
import com.example.RE3.service.AdminService;
import com.example.RE3.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AdminService adminService;
    @Autowired
    private LoginService loginService;


    //Viewing all registers
    @PutMapping("/allUser")
    public ResponseEntity<List<User>>getAllUser(){
        return adminService.getAllUser();
    }

    //------------------User Status------------------
    @GetMapping("/pending_users")
    public ResponseEntity<List<User>>getPendingUsers(){
        List<User> users = adminService.getPendingUsers();
        return ResponseEntity.ok(users);
    }
    @GetMapping("/approve_users")
    public ResponseEntity<List<User>>getApproveUser(){
        List<User> users = adminService.getApproveUser();
        return ResponseEntity.ok(users);
    }
    @GetMapping("/reject_users")
    public ResponseEntity<List<User>>getRejectUser(){
        List<User> users = adminService.getRejectUser();
        return ResponseEntity.ok(users);
    }

    //------------------Approve------------------
    @PutMapping("/api/admin/approve/user/{id}")
    public ResponseEntity<String>approveUser(@PathVariable long id){
        return adminService.getUserApproval(id);
    }
    @PutMapping("/api/admin/Property/user/{id}")
    public ResponseEntity<String>approveProperty(@PathVariable long id){
        return adminService.getPropertyApproval(id);
    }
    //------------------Reject-----------------
    @PutMapping("/api/admin/reject/user/{id}")
    public ResponseEntity<?>rejectUser(@PathVariable long id){
        return adminService.getUserReject(id);
    }
    @PutMapping("/api/admin/reject/property/{id}")
    public ResponseEntity<?>rejectProperty(@PathVariable long id){
        return adminService.getPropertyRejected(id);
    }

}
