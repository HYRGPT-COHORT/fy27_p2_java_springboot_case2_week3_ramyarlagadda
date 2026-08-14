package com.example.its.user.service;

import com.example.its.user.client.IssueClient;
import com.example.its.user.dto.IssueSummary;
import com.example.its.user.dto.LoginRequest;
import com.example.its.user.entity.User;
import com.example.its.user.repository.UserRepository;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

/**
 * Provides business operations for user registration, authentication,
 * user lookup, and retrieving issues assigned to users.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final IssueClient issueClient;

    /**
     * Creates a UserService with the required repository and issue client.
     */
    public UserService(
            UserRepository userRepository,
            IssueClient issueClient
    ) {
        this.userRepository = userRepository;
        this.issueClient = issueClient;
    }

    /**
     * Validates and creates a new user.
     *
     * @param user user details to be created
     * @return the saved user
     * @throws ResponseStatusException if the username is missing, the username
     *         or email already exists, or the role is invalid
     */
    public User createUser(User user) {

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Username is required"
            );
        }

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        if (!"PROJECT_OWNER".equals(user.getRole())
                && !"ASSIGNEE".equals(user.getRole())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Role must be PROJECT_OWNER or ASSIGNEE"
            );
        }

        // The database must generate the ID.
        user.setUserId(null);

        return userRepository.save(user);
    }

    /**
     * Authenticates a user using their email and password.
     */
    public User login(LoginRequest request) {

        if (request == null
                || isBlank(request.getEmail())
                || isBlank(request.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email and password are required"
            );
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid email or password"
                ));

        if (!Objects.equals(user.getPassword(), request.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
            );
        }

        return user;
    }

    /**
     * Retrieves all users from the database.
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Retrieves a user by their unique identifier.
     */
    public User getUserById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with ID: " + userId
                ));
    }

    /**
     * Retrieves issues assigned to a user by their user ID.
     */
    public List<IssueSummary> getIssuesByUserId(Long userId) {

        getUserById(userId);

        try {
            return issueClient.getIssuesByAssignee(userId);
        } catch (FeignException exception) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Issue service is unavailable"
            );
        }
    }

    /**
     * Retrieves issues assigned to a user by their username.
     */
    public List<IssueSummary> getIssuesByUsername(String username) {

        if (isBlank(username)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Username is required"
            );
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with username: " + username
                ));

        return getIssuesByUserId(user.getUserId());
    }

    /**
     * Checks whether a string is null, empty, or contains only whitespace.
     */
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
