package com.auth.Security.config;

import com.auth.Security.service.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig - Spring Security Configuration Class
 * 
 * @Configuration: Marks this class as a Spring configuration class.
 * Spring will scan this class and process all @Bean methods during application startup.
 * 
 * @EnableWebSecurity: Disables Spring Security's default auto-configuration and enables
 * custom security configuration. This annotation tells Spring Security to use this class
 * instead of the default security setup. It's essential for customizing security behavior.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * MyUserDetailsService - Database-backed UserDetailsService
     * 
     * @Autowired: Spring automatically injects the MyUserDetailsService bean.
     * This service loads users from the database instead of in-memory storage.
     * 
     * Why inject it here?
     * - We need to use the database-backed service in AuthenticationProvider
     * - MyUserDetailsService is annotated with @Service, so Spring creates it automatically
     * - We inject it to use it in the authenticationProvider() method
     */
    @Autowired
    private MyUserDetailsService myUserDetailsService;

    /**
     * SecurityFilterChain Bean - Defines the security filter chain for HTTP requests
     * 
     * SecurityFilterChain: A chain of security filters that process incoming HTTP requests.
     * Each request goes through this chain, and filters can authenticate, authorize, or
     * perform other security operations before the request reaches the controller.
     * 
     * HttpSecurity: A builder object that allows configuring web-based security for HTTP requests.
     * It provides a fluent API to configure various security aspects like authentication,
     * authorization, CSRF protection, session management, etc.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        /**
         * CSRF (Cross-Site Request Forgery) Protection Configuration
         * 
         * CSRF: A security vulnerability where an attacker tricks a user into performing
         * actions they didn't intend. Spring Security enables CSRF protection by default.
         * 
         * Disabling CSRF: For REST APIs and stateless applications, CSRF protection is often
         * disabled because:
         * 1. REST APIs typically use token-based authentication (JWT) or Basic Auth
         * 2. Stateless apps don't maintain sessions, making CSRF attacks less effective
         * 3. CSRF tokens are mainly needed for state-changing operations in web forms
         * 
         * Note: Without disabling CSRF, POST/PUT/DELETE requests would be blocked with
         * "403 Forbidden" errors, even with valid Basic Authentication credentials.
         */
        http.csrf(customizer -> customizer.disable());

        /**
         * Authorization Configuration - Who can access what endpoints
         * 
         * authorizeHttpRequests(): Configures authorization rules for HTTP requests.
         * 
         * anyRequest().authenticated(): Requires authentication for ALL incoming requests.
         * This means every endpoint is protected - users must provide valid credentials
         * (username/password) to access any resource.
         * 
         * Alternative patterns:
         * - request.requestMatchers("/public/**").permitAll() - Allow public access
         * - request.requestMatchers("/admin/**").hasRole("ADMIN") - Role-based access
         * - request.requestMatchers("/user/**").hasAnyRole("USER", "ADMIN") - Multiple roles
         */
        http.authorizeHttpRequests(request -> request
                .requestMatchers("/register", "/login")
                .permitAll()
                .anyRequest().authenticated());

        /**
         * Form Login Configuration - DISABLED
         * 
         * formLogin(): Enables Spring Security's default login form.
         * We're disabling it because we have a custom JSON-based login endpoint.
         * 
         * Why disable?
         * - Spring Security's form login intercepts POST /login requests
         * - It expects form-urlencoded data, not JSON
         * - Our custom UserController handles JSON login requests
         * - We want full control over the login response format
         * 
         * If you want to use form login, remove this line or use:
         * http.formLogin(Customizer.withDefaults());
         */
        http.formLogin(customizer -> customizer.disable());

        /**
         * HTTP Basic Authentication Configuration
         * 
         * httpBasic(): Enables HTTP Basic Authentication, which is commonly used for REST APIs.
         * 
         * How it works:
         * 1. Client sends request with Authorization header: "Basic base64(username:password)"
         * 2. Server validates credentials against UserDetailsService
         * 3. If valid, request proceeds; if invalid, returns 401 Unauthorized
         * 
         * Use cases:
         * - REST API testing with tools like Postman
         * - Simple API authentication without complex token management
         * - Microservices communication
         * 
         * Note: Basic Auth sends credentials in every request (base64 encoded, not encrypted).
         * Always use HTTPS in production to protect credentials in transit.
         */
        http.httpBasic(Customizer.withDefaults());

        /**
         * Session Management Configuration
         * 
         * sessionManagement(): Configures how Spring Security handles HTTP sessions.
         * 
         * SessionCreationPolicy.STATELESS: Tells Spring Security not to create or use HTTP sessions.
         * This means:
         * - No session is stored on the server
         * - Each request must include authentication credentials
         * - Perfect for REST APIs and stateless architectures
         * - Commonly used with JWT tokens or Basic Authentication
         * 
         * Other session policies:
         * - ALWAYS: Always create a session if one doesn't exist
         * - IF_REQUIRED: Create session only if required (default)
         * - NEVER: Never create a session, but use existing one if present
         */
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        /**
         * Building the SecurityFilterChain
         * 
         * build(): Constructs and returns the configured SecurityFilterChain.
         * This chain will be registered with Spring Security and applied to all HTTP requests.
         */
        return http.build();
    }

    /**
     * AuthenticationManager Bean - Manages authentication process
     * 
     * AuthenticationManager: The main interface for authentication in Spring Security.
     * It processes authentication requests and delegates to AuthenticationProviders.
     * 
     * AuthenticationConfiguration: Spring Boot's auto-configuration for authentication.
     * It automatically configures the AuthenticationManager with all registered
     * AuthenticationProvider beans (like our authenticationProvider() method).
     * 
     * Why we need this:
     * - Spring Security needs an AuthenticationManager to handle authentication
     * - AuthenticationConfiguration.getAuthenticationManager() returns a pre-configured
     *   AuthenticationManager that includes our custom AuthenticationProvider
     * - This ensures our database-backed authentication is used
     * 
     * @param config AuthenticationConfiguration provided by Spring Boot
     * @return AuthenticationManager configured with our AuthenticationProvider
     * @throws Exception if authentication manager cannot be created
     */


    /**
     * AuthenticationProvider Bean - Defines how authentication is performed
     * 
     * AuthenticationProvider: An interface that processes authentication requests.
     * Spring Security uses this to validate user credentials.
     * 
     * DaoAuthenticationProvider: A concrete implementation that:
     * 1. Retrieves user details from UserDetailsService
     * 2. Compares provided password with stored password using PasswordEncoder
     * 3. Returns an authenticated Authentication object if credentials are valid
     * 
     * Authentication Flow:
     * 1. User submits credentials (username/password)
     * 2. AuthenticationManager delegates to AuthenticationProvider
     * 3. AuthenticationProvider uses UserDetailsService to load user details
     * 4. PasswordEncoder compares provided password with stored password
     * 5. If match, creates authenticated Authentication object
     * 6. SecurityContextHolder stores the authenticated user
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        // Creating a new DaoAuthenticationProvider instance
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        
        /**
         * Password Encoder Configuration
         * 
         * NoOpPasswordEncoder: A password encoder that does NOT encode passwords.
         * It stores and compares passwords in plain text (INSECURE - for demo only!).
         * 
         * IMPORTANT: Using NoOpPasswordEncoder because passwords in database are stored as plain text.
         * If you want to use BCryptPasswordEncoder, you must hash passwords before storing them in database.
         * 
         * WARNING: Never use NoOpPasswordEncoder in production!
         * Use BCryptPasswordEncoder, Argon2PasswordEncoder, or similar secure encoders.
         * 
         * Password encoding ensures that even if database is compromised,
         * attackers cannot see actual passwords (only hashed values).
         */
        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        
        /**
         * UserDetailsService Configuration
         * 
         * setUserDetailsService(): Tells the provider where to load user information.
         * When authentication is needed, the provider will call userDetailsService.loadUserByUsername()
         * to retrieve user details (username, password, roles, etc.).
         * 
         * myUserDetailsService: Uses the database-backed UserDetailsService that loads users
         * from the PostgreSQL database via UserRepo, instead of in-memory storage.
         * 
         * This connects Spring Security to your database:
         * 1. AuthenticationProvider calls myUserDetailsService.loadUserByUsername(username)
         * 2. MyUserDetailsService queries database using UserRepo.findByUsername()
         * 3. Returns UserPrincipal (wraps Users entity) with user details
         * 4. AuthenticationProvider compares passwords using NoOpPasswordEncoder
         * 5. If match, authentication succeeds
         */
        provider.setUserDetailsService(myUserDetailsService);
        
        return provider;
    }

    /**
     * NOTE: In-Memory UserDetailsService (COMMENTED OUT - NOT USED)
     * <p>
     * This method is kept for reference but is NOT being used.
     * We're now using MyUserDetailsService which loads users from the database.
     * <p>
     * If you want to switch back to in-memory users, uncomment this method
     * and change authenticationProvider() to use userDetailsService() instead of myUserDetailsService.
     */
    /*
    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user1 = User.withDefaultPasswordEncoder()
                .username("kaif")
                .password("kaif0786")
                .roles("Users")
                .build();

        UserDetails user2 = User.withDefaultPasswordEncoder()
                .username("bhumi")
                .password("bhumi0786")
                .roles("Admin")
                .build();

        return new InMemoryUserDetailsManager(user1, user2);
    }
    */

    /**
     * NOTE: In-Memory UserDetailsService (COMMENTED OUT - NOT USED)
     *
     * This method is kept for reference but is NOT being used.
     * We're now using MyUserDetailsService which loads users from the database.
     *
     * If you want to switch back to in-memory users, uncomment this method
     * and change authenticationProvider() to use userDetailsService() instead of myUserDetailsService.
     */
    /*
    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user1 = User.withDefaultPasswordEncoder()
                .username("kaif")
                .password("kaif0786")
                .roles("Users")
                .build();

        UserDetails user2 = User.withDefaultPasswordEncoder()
                .username("bhumi")
                .password("bhumi0786")
                .roles("Admin")
                .build();

        return new InMemoryUserDetailsManager(user1, user2);
    }
    */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
       return config.getAuthenticationManager();


    }
}

/**
 * AUTHENTICATION FLOW EXPLANATION:
 * 
 * 1. User submits credentials (via login form or Basic Auth header)
 * 2. Spring Security creates an Authentication object (not yet authenticated)
 * 3. AuthenticationManager receives the Authentication object
 * 4. AuthenticationManager delegates to AuthenticationProvider (our DaoAuthenticationProvider)
 * 5. AuthenticationProvider calls UserDetailsService.loadUserByUsername(username)
 * 6. UserDetailsService returns UserDetails (from InMemoryUserDetailsManager)
 * 7. AuthenticationProvider uses PasswordEncoder to compare passwords
 * 8. If passwords match, AuthenticationProvider creates an authenticated Authentication object
 * 9. SecurityContextHolder stores the authenticated Authentication object
 * 10. User can now access protected resources
 * 
 * This AuthenticationProvider can be extended to connect to databases, LDAP servers,
 * or other external authentication systems by implementing custom UserDetailsService.
 */
/*
when you pass your details like username and password in the login form and
that object when your server recieves that is authenticated object which is still not authenticated it goes to something callec authentication provider
who will provide the server of  checking it and validitating it and then make it as authentication object
this authenctission provider can be used to connect to some database service
 */