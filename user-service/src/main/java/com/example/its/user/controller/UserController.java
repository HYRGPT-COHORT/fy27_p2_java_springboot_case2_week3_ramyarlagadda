package com.example.its.user.controller;

import com.example.its.user.dto.IssueSummary;
import com.example.its.user.dto.LoginRequest;
import com.example.its.user.entity.User;
import com.example.its.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller that provides endpoints for user management.
 *
 * <p>This controller supports user creation, login, user lookup,
 * and retrieval of issues assigned to users.</p>
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * Creates a controller with the required user service.
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Retrieves all users.
     *
     * @return response containing the list of users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    /**
     * Creates a new user.
     *
     * @param user user details received from the request body
     * @return response containing the created user
     */
    @PostMapping
    public ResponseEntity<User> createUser(
            @RequestBody User user
    ) {
        User savedUser = userService.createUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }

    /**
     * Authenticates a user using the provided login details.
     *
     * @param request login request containing the user's email and password
     * @return response containing the authenticated user
     */
    @PostMapping("/login")
    public ResponseEntity<User> login(
            @RequestBody LoginRequest request
    ) {
        User loggedInUser = userService.login(request);

        return ResponseEntity.ok(loggedInUser);
    }

    /**
     * Retrieves issues assigned to a user by user ID.
     *
     * @param userId unique identifier of the user
     * @return response containing the user's assigned issues
     */
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueSummary>> getIssuesByUserId(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                userService.getIssuesByUserId(userId)
        );
    }

    /**
     * Retrieves issues assigned to a user by username.
     *
     * @param username username of the user
     * @return response containing the user's assigned issues
     */
    @GetMapping("/username/{username}/issues")
    public ResponseEntity<List<IssueSummary>> getIssuesByUsername(
            @PathVariable String username
    ) {
        return ResponseEntity.ok(
                userService.getIssuesByUsername(username)
        );
    }

    /**
     * Retrieves a user by their unique identifier.
     *
     * @param userId unique identifier of the user
     * @return response containing the requested user
     */
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(
            @PathVariable Long userId
    ) {
        return ResponseEntity.ok(
                userService.getUserById(userId)
        );
    }
}
