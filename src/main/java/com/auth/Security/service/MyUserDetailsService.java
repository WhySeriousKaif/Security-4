package com.auth.Security.service;

import com.auth.Security.models.UserPrincipal;
import com.auth.Security.models.Users;
import com.auth.Security.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * MyUserDetailsService - Custom UserDetailsService Implementation
 * 
 * @Service: Marks this class as a Spring service component.
 * Spring automatically detects and registers it during component scanning.
 * 
 * UserDetailsService: Spring Security's core interface for loading user-specific data.
 * It's the bridge between your user storage (database) and Spring Security.
 * 
 * Why Custom UserDetailsService?
 * - Spring Security needs to load user details during authentication
 * - Default implementation (InMemoryUserDetailsManager) only works with in-memory users
 * - We need to load users from database, so we implement this interface
 * - This service connects Spring Security to our database via UserRepo
 * 
 * Authentication Flow with UserDetailsService:
 * 1. User submits credentials (username/password)
 * 2. AuthenticationProvider calls loadUserByUsername(username)
 * 3. This method loads user from database via UserRepo
 * 4. Returns UserDetails (UserPrincipal) containing user info
 * 5. AuthenticationProvider compares passwords
 * 6. If match, authentication succeeds
 */
@Service
public class MyUserDetailsService implements UserDetailsService {

    /**
     * UserRepo - Database Repository for Users
     * 
     * @Autowired: Spring's dependency injection annotation.
     * Spring automatically injects a UserRepo implementation at runtime.
     * 
     * Dependency Injection (DI):
     * - Spring manages object creation and dependencies
     * - No need to manually create UserRepo instance
     * - Spring provides the implementation automatically
     * - Promotes loose coupling and testability
     * 
     * How it works:
     * 1. Spring scans for @Repository interfaces
     * 2. Creates proxy implementations automatically
     * 3. Injects them into @Autowired fields
     * 4. We can use repo methods without manual instantiation
     */
    @Autowired
    private UserRepo repo;

    /**
     * loadUserByUsername() - Loads user details by username
     * 
     * This is the core method of UserDetailsService interface.
     * Spring Security calls this method during authentication to load user information.
     * 
     * Method Flow:
     * 1. Receives username from authentication request
     * 2. Queries database using UserRepo.findByUsername(username)
     * 3. If user not found, throws UsernameNotFoundException
     * 4. If found, wraps Users entity in UserPrincipal (implements UserDetails)
     * 5. Returns UserPrincipal containing user details for authentication
     * 
     * UsernameNotFoundException:
     * - Spring Security exception for when user is not found
     * - AuthenticationProvider catches this and fails authentication
     * - Results in 401 Unauthorized response
     * 
     * UserPrincipal:
     * - Adapter class that converts Users entity to UserDetails
     * - Provides password, authorities, and account status to Spring Security
     * - Used by AuthenticationProvider for password comparison
     * 
     * @param username The username to load user details for
     * @return UserDetails (UserPrincipal) containing user information
     * @throws UsernameNotFoundException if user is not found in database
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

        /**
         * Step 1: Query Database for User
         * 
         * repo.findByUsername(username): Calls Spring Data JPA repository method.
         * Spring automatically generates SQL: SELECT * FROM users WHERE username = ?
         * 
         * Returns Users entity if found, null if not found.
         * 
         * Debug logging: Print the username being searched to help troubleshoot.
         */
        System.out.println("MyUserDetailsService: Searching for username: '" + username + "'");
        Users user = repo.findByUsername(username);
        
        /**
         * Step 2: Validate User Exists
         * 
         * If user is null, the username doesn't exist in the database.
         * Possible reasons:
         * - Username doesn't exist in database
         * - Case sensitivity mismatch (PostgreSQL is case-sensitive)
         * - Table name mismatch (should be "users" lowercase)
         * - Database connection issue
         * 
         * We must throw UsernameNotFoundException to signal authentication failure.
         */
        if(user == null){
            System.out.println("User not found in database for username: '" + username + "'");
            System.out.println("Make sure the username exists in the 'users' table and matches exactly (case-sensitive)");
            throw new UsernameNotFoundException("user not found");
        }
        
        System.out.println("User found: " + user.getUsername());
        System.out.println("Stored password (first 20 chars): " + 
            (user.getPassword() != null ? user.getPassword().substring(0, Math.min(20, user.getPassword().length())) : "null"));

        /**
         * Step 3: Convert to UserDetails
         * 
         * UserPrincipal wraps the Users entity and implements UserDetails interface.
         * This provides Spring Security with:
         * - Username and password (for authentication)
         * - Authorities/roles (for authorization)
         * - Account status flags (enabled, expired, locked, etc.)
         * 
         * AuthenticationProvider will use this UserDetails to:
         * 1. Compare provided password with stored password
         * 2. Check account status (enabled, expired, locked)
         * 3. Create authenticated Authentication object if valid
         */
        return  new UserPrincipal(user);
    }
}
