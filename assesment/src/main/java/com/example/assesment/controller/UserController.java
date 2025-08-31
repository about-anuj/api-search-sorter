package com.example.assesment.controller;

import com.example.assesment.model.User;
import com.example.assesment.service.IUserService;
import com.example.assesment.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private final IUserService userService;
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    // Load all users from external API
    @PostMapping("/load")
    public ResponseEntity<?> loadUsers() {
        try {
            logger.info("Request received to load users from external API");
            List<User> users = userService.loadUsers();
            logger.info("Loaded {} users into the in-memory database", users.size());

            if (users.isEmpty()) {
                logger.warn("No users were loaded from the external API");
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .body("No users were loaded from the external API");
            }

            return ResponseEntity.ok(users);
        } catch (Exception e) {
            logger.error("Error loading users from external API", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while loading users");
        }
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchUsers(@RequestParam String text) {
        try {
            logger.info("Searching users with text: {}", text);
            List<User> users = userService.searchUsers(text);
            logger.info("Found {} users matching search text '{}'", users.size(), text);

            if (users.isEmpty()) {
                logger.warn("No users found matching search text '{}'", text);
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No users found matching search text: " + text);
            }

            return ResponseEntity.ok(users);
        } catch (Exception e) {
            logger.error("Error searching users with text: {}", text, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while searching users"+ e.getMessage());
        }
    }


    // Find by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            logger.info("Fetching user by ID: {}", id);
            User user = userService.findById(id);

            if (user != null) {
                logger.info("User found: {} {}", user.getFirstName(), user.getLastName());
                return ResponseEntity.ok(user);
            } else {
                logger.warn("User not found with ID: {}", id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No user found with ID: " + id);
            }
        } catch (Exception e) {
            logger.error("Error fetching user by ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while fetching the user"+ e.getMessage());
        }
    }


    // Find by email
    @GetMapping("/email")
    public ResponseEntity<?> getByEmail(@RequestParam String email) {
        try {
            logger.info("Fetching user by email: {}", email);
            User user = userService.findByEmail(email);

            if (user != null) {
                logger.info("User found: {} {}", user.getFirstName(), user.getLastName());
                return ResponseEntity.ok(user);
            } else {
                logger.warn("User not found with email: {}", email);
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No user found with email: " + email);
            }
        } catch (Exception e) {
            logger.error("Error fetching user by email: {}", email, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while fetching the user"+ e.getMessage());
        }
    }
    @PostConstruct
    public void init() {
        try {
            logger.info("Application started: loading users from external API...");
            List<User> users = userService.loadUsers();
            logger.info("Loaded {} users into the in-memory database", users.size());
        } catch (Exception e) {
            logger.error("Error loading users on application startup", e);
        }
    }
}
