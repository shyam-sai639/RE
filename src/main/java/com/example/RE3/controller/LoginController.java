package com.example.RE3.controller;

import com.example.RE3.model.LoginRequest;
import com.example.RE3.model.User;
import com.example.RE3.repository.UserRepository;
import com.example.RE3.service.LoginService;
import com.example.RE3.wallet.Wallet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin("http://localhost:8000")
@RestController
@RequestMapping("/api")
public class LoginController {
    @Autowired
    private LoginService loginService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?>registerUser(@RequestBody User user){
        Wallet wallet = new Wallet();
        user.setPublicKey(wallet.getPrivateKeyHex());
        user.setPrivateKey(wallet.getPublicKeyHex());
        user.setWalletAddress(wallet.getAddress());
        return loginService.registerUser(user);
    }

    public ResponseEntity<?>sahith(@PathVariable long id){
        return loginService.getSahith(id);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        Optional<User> userOptional = (Optional<User>) loginService.loginUser(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if (userOptional.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
        User user = userOptional.get();
        return ResponseEntity
                .ok("Login successful:" + user.getName());
    }
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> userList = loginService.getAllUser();

        if (userList.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.ok(userList);
    }
    @PostMapping("/logout")
    public ResponseEntity<String>logoutUser(HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session!=null){
            session.invalidate();
            return ResponseEntity.ok("logged out successfully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No active session found");
    }

}
