package com.example.its.user.repository;

import com.example.its.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for performing database operations on User entities.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a user by email address.
     *
     * @param email email address to search for
     * @return optional containing the matching user, if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Finds a user by username.
     *
     * @param username username to search for
     * @return optional containing the matching user, if found
     */
    Optional<User> findByUsername(String username);

    /**
     * Checks whether a user exists with the given email address.
     *
     * @param email email address to check
     * @return true if a user exists with the email; otherwise, false
     */
    boolean existsByEmail(String email);

    /**
     * Checks whether a user exists with the given username.
     *
     * @param username username to check
     * @return true if a user exists with the username; otherwise, false
     */
    boolean existsByUsername(String username);
}
