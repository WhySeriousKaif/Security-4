package com.auth.Security.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Users - JPA Entity representing a User in the database
 * 
 * @Entity: Marks this class as a JPA (Java Persistence API) entity.
 * JPA is a specification for managing relational data in Java applications.
 * 
 * @Table(name = "users"): Explicitly specifies the database table name.
 * Without this, JPA would use "Users" (class name) which might not match
 * your actual database table name (especially in PostgreSQL where case matters).
 * 
 * What @Entity does:
 * - Tells JPA that this class maps to a database table
 * - By default, table name is the same as class name (case-sensitive)
 * - JPA will automatically create/manage the database table
 * - Enables Object-Relational Mapping (ORM) - converting Java objects to database rows
 * 
 * JPA/Hibernate:
 * - Automatically generates SQL queries
 * - Handles database operations (CRUD)
 * - Manages relationships between entities
 * - Provides transaction management
 */
@Entity
@Table(name = "users")
public class Users {

    /**
     * Primary Key - Unique identifier for each user
     * 
     * @Id: Marks this field as the primary key of the database table.
     * Primary key uniquely identifies each row in the table.
     * 
     * Note: Using jakarta.persistence.Id for JPA entities (correct import).
     * org.springframework.data.annotation.Id is for Spring Data MongoDB, not JPA.
     */
    @Id
    private int id;
    
    /**
     * Username - User's login username
     * Maps to a column in the database table
     */
    private  String username;
    
    /**
     * Password - User's password (should be encoded/hashed in production)
     * 
     * Security Note: In production, passwords should NEVER be stored in plain text.
     * Always use password encoding (BCrypt, Argon2, etc.) before storing.
     */
    private  String password;

    /**
     * Getter for ID
     * 
     * @return User ID
     */
    public int getId() {
        return id;
    }

    /**
     * Setter for ID
     * 
     * @param id User ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter for Username
     * 
     * @return Username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Setter for Username
     * 
     * @param username Username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Getter for Password
     * 
     * @return Password (encoded/hashed in production)
     */
    public String getPassword() {
        return password;
    }

    /**
     * Setter for Password
     * 
     * @param password Password to set (should be encoded before setting)
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * toString() - String Representation
     * 
     * Overrides Object.toString() to provide a meaningful string representation.
     * 
     * Used for:
     * - Debugging and logging
     * - Displaying object information
     * - Comparing objects (though equals() is preferred)
     * 
     * @return String representation of the User object
     */
    @Override
    public String  toString() {
        return "Users{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
