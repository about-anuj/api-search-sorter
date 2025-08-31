package com.example.assesment.repository;

import com.example.assesment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Free text search on firstName, lastName, ssn
    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE %:text% OR LOWER(u.lastName) LIKE %:text% OR LOWER(u.ssn) LIKE %:text%")
    List<User> searchByText(String text);

    Optional<User> findByEmail(String email);
}
