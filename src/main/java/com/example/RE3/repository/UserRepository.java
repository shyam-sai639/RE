package com.example.RE3.repository;

import com.example.RE3.model.User;
import com.example.RE3.model.status.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);

    boolean existsByUniqueId(String uniqueId);

    Optional<User> findByEmail(String email);
    List<User> findByUserStatus(UserStatus status);

}
