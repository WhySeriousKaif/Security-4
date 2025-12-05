package com.auth.Security.models;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

/**
 * UserPrincipal - Adapter class that converts Users entity to UserDetails
 * 
 * UserDetails: Spring Security's core interface that represents a user's security information.
 * It contains:
 * - Username and password
 * - Authorities (roles/permissions)
 * - Account status flags (enabled, expired, locked, etc.)
 * 
 * Why UserPrincipal?
 * - Spring Security works with UserDetails, not custom entity classes
 * - Our Users entity doesn't implement UserDetails
 * - UserPrincipal acts as an adapter/wrapper to convert Users to UserDetails
 * - This allows Spring Security to work with our database entities
 * 
 * Adapter Pattern: This class follows the Adapter design pattern,
 * adapting the Users entity to the UserDetails interface that Spring Security expects.
 */
public class UserPrincipal implements UserDetails {
    
    /**
     * Wrapped Users Entity
     * 
     * This is the actual user entity from the database.
     * UserPrincipal wraps it and provides UserDetails interface methods.
     */
    private Users user;
    
    /**
     * Constructor - Creates a UserPrincipal from a Users entity
     * 
     * @param user The Users entity to wrap
     */
    public UserPrincipal(Users user) {
        this.user=user;
    }

    /**
     * getAuthorities() - Returns the user's granted authorities (roles/permissions)
     * 
     * GrantedAuthority: Represents an authority granted to the user.
     * Can be a role (ROLE_USER, ROLE_ADMIN) or a permission.
     * 
     * SimpleGrantedAuthority: A simple implementation of GrantedAuthority.
     * 
     * Collections.singleton(): Creates an immutable set containing a single element.
     * 
     * Note: Currently hardcoded to "USER" role. In production, you might:
     * - Store roles in database
     * - Load roles from Users entity or related table
     * - Support multiple roles per user
     * 
     * @return Collection of granted authorities (roles/permissions)
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton( new SimpleGrantedAuthority(("USER")));
    }

    /**
     * getPassword() - Returns the user's password
     * 
     * This password will be compared with the provided password during authentication.
     * The comparison is done by PasswordEncoder in AuthenticationProvider.
     * 
     * @return User's password (should be encoded/hashed)
     */
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    /**
     * getUsername() - Returns the username used to authenticate
     * 
     * This username is used to load the user from the database.
     * 
     * @return Username
     */
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    /**
     * isAccountNonExpired() - Checks if the account has not expired
     * 
     * Account Expiration: A security feature that allows accounts to expire
     * after a certain period (e.g., 90 days).
     * 
     * If false, user cannot authenticate even with correct credentials.
     * 
     * Currently hardcoded to true. In production, you might:
     * - Check expiration date from database
     * - Compare with current date
     * - Return false if account is expired
     * 
     * @return true if account is not expired, false otherwise
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * isAccountNonLocked() - Checks if the account is not locked
     * 
     * Account Locking: A security feature that locks accounts after
     * multiple failed login attempts (e.g., 5 failed attempts).
     * 
     * If false, user cannot authenticate even with correct credentials.
     * 
     * Currently hardcoded to true. In production, you might:
     * - Track failed login attempts
     * - Lock account after threshold
     * - Unlock after time period or admin action
     * 
     * @return true if account is not locked, false otherwise
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * isCredentialsNonExpired() - Checks if the credentials (password) have not expired
     * 
     * Credential Expiration: A security feature that requires users to change
     * their password periodically (e.g., every 90 days).
     * 
     * If false, user cannot authenticate even with correct credentials.
     * 
     * Currently hardcoded to true. In production, you might:
     * - Track password creation/change date
     * - Compare with expiration policy
     * - Force password change if expired
     * 
     * @return true if credentials are not expired, false otherwise
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * isEnabled() - Checks if the account is enabled
     * 
     * Account Enabled: A flag that allows admins to enable/disable accounts.
     * Disabled accounts cannot authenticate.
     * 
     * If false, user cannot authenticate even with correct credentials.
     * 
     * Currently hardcoded to true. In production, you might:
     * - Store enabled flag in database
     * - Allow admins to enable/disable accounts
     * - Check this flag during authentication
     * 
     * @return true if account is enabled, false otherwise
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}
