package com.auth.Security.models;

/**
 * Student - Entity/Model Class representing a Student
 * 
 * This is a Plain Old Java Object (POJO) that represents student data.
 * It follows the JavaBean convention with:
 * - Private fields
 * - Public getter and setter methods
 * - No-argument constructor (implicit if no constructors defined)
 * 
 * Model/Entity Classes:
 * - Represent data structures in the application
 * - Used to transfer data between layers (Controller, Service, Repository)
 * - Can be serialized to JSON/XML for API responses
 * - Can be deserialized from JSON/XML in API requests
 * 
 * Spring automatically converts these objects to/from JSON using Jackson
 * when used in @RestController methods.
 */
public class Student {
    
    /**
     * Student ID - Unique identifier for each student
     */
    private  int id;
    
    /**
     * Student Name
     */
    private  String name;
    
    /**
     * Student Marks/Grades
     * Note: Using String type for marks. In production, consider using
     * Integer, Double, or BigDecimal depending on requirements.
     */
    private String marks;

    /**
     * Constructor - Creates a new Student instance
     * 
     * @param id Student ID
     * @param name Student name
     * @param marks Student marks
     */
    public Student(int id, String name, String marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    /**
     * Getter for ID
     * 
     * Getters: Public methods that return the value of private fields.
     * Follow JavaBean naming convention: getFieldName()
     * 
     * @return Student ID
     */
    public int getId() {
        return id;
    }

    /**
     * Setter for ID
     * 
     * Setters: Public methods that set the value of private fields.
     * Follow JavaBean naming convention: setFieldName()
     * 
     * @param id Student ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter for Name
     * 
     * @return Student name
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for Name
     * 
     * @param name Student name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for Marks
     * 
     * @return Student marks
     */
    public String getMarks() {
        return marks;
    }

    /**
     * Setter for Marks
     * 
     * @param marks Student marks to set
     */
    public void setMarks(String marks) {
        this.marks = marks;
    }
}
