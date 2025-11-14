package com.example.RE3.service;

import com.example.RE3.model.User;
import com.example.RE3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.RE3.model.status.Role;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class LoginServiceImpl implements LoginService{
    @Autowired
    private UserRepository userRepository;
    @Override
    public ResponseEntity<String> registerUser(User user) {
        if(userRepository.existsByEmail(user.getEmail())){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email already exists please try different email");
        }
       if(userRepository.existsByUniqueId(user.getUniqueId())){
           return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("This id already exists");
       }
       if(user.getRoleSet()==null||user.getRoleSet().isEmpty()){
           Set<Role> roleSet = new HashSet<>();
           roleSet.add(Role.SELLER);
           roleSet.add(Role.BUYER);
           user.setRoleSet(roleSet);

       }
       userRepository.save(user);
       return ResponseEntity.status(HttpStatus.CREATED).body("User details are successfully created\n name"+user.getName()
       +"Email:"+user.getEmail()+"UniqueId:"+user.getUniqueId());
    }

    @Override
    public Optional<User> loginUser(String email, String password) {

        if (email.isEmpty() || email == null) {
            return Optional.empty();
        }
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if(optionalUser.isEmpty()){
            return Optional.empty();
        }
        User user = optionalUser.get();
        if(!user.getPassword().equals(password)){
            return Optional.empty();
        }
        //successful login
        return Optional.of(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public ResponseEntity<?> getSahith(long id) {
        return null;
    }
}
