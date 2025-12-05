package com.auth.Security.repo;

import com.auth.Security.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * UserRepo - Spring Data JPA Repository Interface for Users Entity
 * 
 * @Repository: Marks this interface as a Spring Data repository.
 * Spring automatically creates a proxy implementation at runtime.
 * 
 * Spring Data JPA:
 * - Provides automatic implementation of repository interfaces
 * - Reduces boilerplate code (no need to write CRUD methods manually)
 * - Generates SQL queries automatically based on method names
 * - Handles database operations transparently
 * 
 * JpaRepository<Users, Integer>:
 * - Generic interface from Spring Data JPA
 * - First parameter (Users): The entity type this repository manages
 * - Second parameter (Integer): The type of the primary key (ID)
 * 
 * JpaRepository provides many built-in methods:
 * - save(entity) - Save or update an entity
 * - findById(id) - Find entity by primary key
 * - findAll() - Find all entities
 * - deleteById(id) - Delete entity by ID
 * - count() - Count total entities
 * - existsById(id) - Check if entity exists
 * - And many more...
 */
@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    
    /**
     * findByUsername() - Custom Query Method
     * 
     * Spring Data JPA Query Methods:
     * - Spring automatically implements methods based on naming convention
     * - Method name is parsed to generate SQL query
     * - No implementation needed - Spring creates it automatically!
     * 
     * Naming Convention:
     * - findBy + FieldName (capitalized)
     * - Spring generates: SELECT * FROM users WHERE username = ?
     * 
     * Query Method Patterns:
     * - findByUsername(String username) - Find by username
     * - findByUsernameAndPassword(String u, String p) - Find by multiple fields
     * - findByUsernameContaining(String keyword) - LIKE query
     * - findByUsernameOrderByIdDesc(String u) - With ordering
     * - countByUsername(String u) - Count matching records
     * 
     * This method will be used by MyUserDetailsService to load users
     * during authentication.
     * 
     * @param username The username to search for
     * @return Users entity if found, null otherwise
     */
    Users findByUsername(String username);
}
