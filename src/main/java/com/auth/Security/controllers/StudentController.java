package com.auth.Security.controllers;

import com.auth.Security.models.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * StudentController - REST Controller for Student Management
 * 
 * This controller handles CRUD operations for Student entities.
 * It demonstrates:
 * - GET endpoint to retrieve all students
 * - POST endpoint to add a new student
 * - CSRF token retrieval endpoint
 * 
 * Note: This is a simple in-memory implementation for demonstration.
 * In production, you would typically use a database via a repository.
 */
@RestController
public class StudentController {
    
    /**
     * In-Memory Student Storage
     * 
     * This is a simple in-memory list to store students.
     * Data is lost when the application restarts (not persistent).
     * 
     * List.of(): Creates an immutable list (Java 9+).
     * We wrap it in ArrayList to make it mutable so we can add/remove students.
     * 
     * In production, replace this with a database-backed repository.
     */
    private List<Student>students=new ArrayList<>(List.of(
            new Student(1,"kaif","89"),
            new Student(2,"bhumi","78")
    ));
    
    /**
     * getStudents() - Retrieve All Students
     * 
     * @GetMapping("/students"): Maps HTTP GET requests to "/students" endpoint.
     * 
     * HTTP GET Request:
     * - Used for retrieving data (read operation)
     * - Should be idempotent (same request = same result)
     * - No request body required
     * - Returns data in response body
     * 
     * Return Type: List<Student>
     * Spring automatically serializes the List<Student> to JSON format
     * using Jackson (default JSON library in Spring Boot).
     * 
     * Example Response (JSON):
     * [
     *   {"id": 1, "name": "kaif", "marks": "89"},
     *   {"id": 2, "name": "bhumi", "marks": "78"}
     * ]
     * 
     * @return List of all students
     */
    @GetMapping("/students")
    public List<Student> getStudents(){
        return  students;
    }
    
    /**
     * addStudent() - Create a New Student
     * 
     * @PostMapping("/students"): Maps HTTP POST requests to "/students" endpoint.
     * 
     * HTTP POST Request:
     * - Used for creating new resources
     * - Request body contains the data to create
     * - Not idempotent (multiple requests create multiple resources)
     * 
     * @RequestBody: Tells Spring to deserialize the JSON request body
     * into a Student object. Spring uses Jackson to automatically convert
     * JSON to Java object.
     * 
     * Example Request Body (JSON):
     * {
     *   "id": 3,
     *   "name": "alice",
     *   "marks": "95"
     * }
     * 
     * Spring automatically:
     * 1. Reads JSON from request body
     * 2. Maps JSON fields to Student object properties
     * 3. Creates Student instance
     * 4. Passes it to this method
     * 
     * @param student Student object created from JSON request body
     * @return The created student (typically returned with 201 Created status)
     */
    @PostMapping("/students")
    public  Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
    
    /**
     * csrfToken() - Retrieve CSRF Token
     * 
     * @GetMapping("/csrf-token"): Maps HTTP GET requests to "/csrf-token" endpoint.
     * 
     * CSRF Token: A security token used to prevent Cross-Site Request Forgery attacks.
     * 
     * How CSRF Protection Works:
     * 1. Server generates a unique CSRF token for each session
     * 2. Token is stored in session and sent to client (usually in a hidden form field)
     * 3. Client must include this token in subsequent requests
     * 4. Server validates the token before processing the request
     * 5. If token is missing or invalid, request is rejected
     * 
     * request.getAttribute("_csrf"): Spring Security stores the CSRF token
     * in the request attributes with the key "_csrf".
     * 
     * CsrfToken: Contains:
     * - Token value (the actual token string)
     * - Parameter name (usually "_csrf")
     * - Header name (usually "X-CSRF-TOKEN")
     * 
     * Use Case: Frontend applications can call this endpoint to get the CSRF token
     * and include it in subsequent POST/PUT/DELETE requests.
     * 
     * Note: Since CSRF is disabled in SecurityConfig, this endpoint may return null.
     * 
     * @param request HttpServletRequest containing the CSRF token
     * @return CsrfToken object or null if CSRF is disabled
     */
    @GetMapping("/csrf-token")
    public CsrfToken csrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
