package com.auth.Security.controllers;

import com.auth.Security.models.Users;
import com.auth.Security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    public UserService userService;


    @PostMapping("/register")
    public  Users register(@RequestBody Users user){
        return userService.register(user);

    }
    /**
     * login() - Custom JSON Login Endpoint
     * 
     * @PostMapping("/login"): Maps HTTP POST requests to "/login" endpoint.
     * 
     * This is a custom login endpoint that accepts JSON credentials.
     * Unlike Spring Security's default form login, this endpoint:
     * - Accepts JSON request body
     * - Returns JSON response
     * - Uses AuthenticationManager for authentication
     * 
     * @RequestBody: Deserializes JSON request body into Users object.
     * Expected JSON format:
     * {
     *   "username": "kaif",
     *   "password": "kaif0786@"
     * }
     * 
     * @param user Users object containing username and password from JSON
     * @return "Success" if authentication succeeds, "failure" otherwise
     */
    @PostMapping("/login")
    public String login(@RequestBody Users user){
        System.out.println("Login attempt for username: " + user.getUsername());
        return userService.verify(user);
    }
}
