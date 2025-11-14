package com.example.RE3.controller;

import com.example.RE3.model.LoginRequest;
import com.example.RE3.model.Property;
import com.example.RE3.model.Transaction;
import com.example.RE3.repository.UserRepository;
import com.example.RE3.service.UserService;
import com.example.RE3.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.web3j.abi.datatypes.primitive.Long;

import java.util.List;

@RestController
@RequestMapping("/api/user_control")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PropertyService propertyService;

    @GetMapping("/transaction/{id}")
    public ResponseEntity<List<Transaction>>userTransaction(@PathVariable long id){
        List<Transaction> transactions = userService.getTransactions(id);
        return ResponseEntity.ok(transactions);
    }
    @GetMapping("/property/{id}")
    public ResponseEntity<List<Property>>userProperty(@PathVariable long id){
        List<Property> properties= userService.getProperty(id);
        return ResponseEntity.ok(properties);
    }
    @GetMapping("prop/{id}")
    public ResponseEntity<List<Property>>getProperty(@PathVariable long id){
        List<Property> propertyList = propertyService.getPropertyById(id);
        return ResponseEntity.ok(propertyList);
    }
    @PutMapping("/edit_user/{edit}/{edit_detail}/{id}")
    public ResponseEntity<String> userEdit(@PathVariable String edit, @PathVariable String edit_detail, @PathVariable long id, @RequestBody LoginRequest loginRequest){
        return userService.getEditDetails(edit,id,loginRequest,edit_detail);
    }
    //------------------Property------------------
    @PostMapping("/add/property/{userId}/{uniqueId}")
    public ResponseEntity<?> propertyUser(
            @RequestBody Property property,
            @PathVariable long userId,
            @PathVariable String uniqueId) {
        String propertyId = property.getPropertyId();
        if (propertyId == null || propertyId.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Please enter property id");
        }
        String result = propertyService.getCheckProperty(propertyId);
        if ("FOUND".equals(result)) {
            return ResponseEntity.status(409)
                    .body("Property already exists in database.\nPlease enter different Property Id");
        }
        return propertyService.getPropertyUser(property, uniqueId, userId);
    }

}
