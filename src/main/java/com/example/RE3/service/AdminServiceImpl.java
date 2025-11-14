package com.example.RE3.service;

import com.example.RE3.model.Property;
import com.example.RE3.model.User;
import com.example.RE3.model.status.PropertyStatus;
import com.example.RE3.model.status.UserStatus;
import com.example.RE3.repository.PropertyRepository;
import com.example.RE3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService{
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PropertyRepository propertyRepository;

    @Override
    public ResponseEntity<List<User>> getAllUser() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
    @Override
    public List<User> getPendingUsers(){
        return userRepository.findByUserStatus(UserStatus.PENDING);
    }
    @Override
    public List<User> getApproveUser() {
        return userRepository.findByUserStatus(UserStatus.APPROVED);
    }
    @Override
    public List<User> getRejectUser() {
        return userRepository.findByUserStatus(UserStatus.REJECTED);
    }

    @Override
    public ResponseEntity<String> getPropertyApproval(long id) {
        Optional<Property> optionalProperty = propertyRepository.findById(id);
        if(optionalProperty.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        Property property = optionalProperty.get();
        if(property.getPropertyStatus(PropertyStatus.REJECTED)!=PropertyStatus.PENDING||property.getPropertyStatus(PropertyStatus.REJECTED)!=PropertyStatus.REJECTED){
            property.setPropertyStatus(PropertyStatus.APPROVED);
            propertyRepository.save(property);
            return ResponseEntity.ok("Property approved");
        }else{
            return ResponseEntity.ok("Already approved");
        }
    }

    @Override
    public ResponseEntity<?> getPropertyRejected(long id) {
        Optional<Property> optionalProperty = propertyRepository.findById(id);
        if (optionalProperty.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Property not found");
        }
        Property property = optionalProperty.get();
        if(property.getPropertyStatus(PropertyStatus.REJECTED)==PropertyStatus.APPROVED||property.getPropertyStatus(PropertyStatus.REJECTED)==PropertyStatus.PENDING){
            property.getPropertyStatus(PropertyStatus.REJECTED);
            propertyRepository.save(property);
            return ResponseEntity.ok("Property rejected");
        }else{
            return ResponseEntity.ok("Already rejected");
        }
    }

    @Override
    public ResponseEntity<String> getUserApproval(long id) {
       Optional<User> userOptional = userRepository.findById(id);
       if(userOptional.isEmpty()){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
       }
       User user = userOptional.get();
       if(user.getUserStatus()!=UserStatus.APPROVED){
           user.setUserStatus(UserStatus.APPROVED);
           userRepository.save(user);
           return ResponseEntity.ok("User has been approved");
       }
       else{
           return ResponseEntity.ok("User is already approved");
       }
    }
    @Override
    public ResponseEntity<?> getUserReject(long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        User user = userOptional.get();
        if(user.getUserStatus()==UserStatus.APPROVED||user.getUserStatus()==UserStatus.PENDING){
            user.setUserStatus(UserStatus.REJECTED);
            userRepository.save(user);
            return ResponseEntity.ok("User has been rejected");
        }else{
            return ResponseEntity.ok("User already has been rejected: "+user.getName());
        }
    }
}
