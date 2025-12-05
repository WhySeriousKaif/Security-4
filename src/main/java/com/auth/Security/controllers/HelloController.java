package com.auth.Security.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloController - REST Controller for Hello Endpoint
 * 
 * @RestController: A specialized version of @Controller annotation.
 * It combines @Controller and @ResponseBody annotations.
 * 
 * What it does:
 * - Marks this class as a Spring MVC controller
 * - Automatically converts return values to JSON/XML (via @ResponseBody)
 * - Handles HTTP requests and returns HTTP responses
 * - No need to use @ResponseBody on each method
 * 
 * Spring Boot automatically detects @RestController during component scanning
 * and registers it to handle incoming HTTP requests.
 */
@RestController
public class HelloController {

    /**
     * Greet() - Root Endpoint Handler
     * 
     * @GetMapping("/"): Maps HTTP GET requests to the root path ("/") to this method.
     * 
     * HTTP Method Mapping:
     * - @GetMapping: Handles GET requests (read operations)
     * - @PostMapping: Handles POST requests (create operations)
     * - @PutMapping: Handles PUT requests (update operations)
     * - @DeleteMapping: Handles DELETE requests (delete operations)
     * 
     * HttpServletRequest: Represents the incoming HTTP request.
     * Provides access to:
     * - Request headers, parameters, body
     * - Session information
     * - Request attributes
     * - Client information
     * 
     * getSession().getId(): Retrieves the current HTTP session ID.
     * 
     * Session: A server-side mechanism to maintain state between requests.
     * Each session has a unique ID that identifies the user's session.
     * 
     * Note: Since SecurityConfig sets SessionCreationPolicy.STATELESS,
     * sessions may not be created. In stateless mode, this might return null
     * or a temporary session ID.
     * 
     * @param req HttpServletRequest object containing request information
     * @return A greeting string concatenated with the session ID
     */
    @GetMapping("/")
    public String Greet(HttpServletRequest req){
        return "hello kaif"+req.getSession().getId();
    }
}
