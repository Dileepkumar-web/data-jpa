package com.example.studentdata.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table; // Optional: specify table name explicitly

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Marks this class as a JPA entity
@Table(name = "students") // Maps to a table named 'students' in the DB
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok: Generates a no-argument constructor
@AllArgsConstructor // Lombok: Generates a constructor with all arguments
public class Student {

    @Id // Specifies the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates ID for new entities
    private Long id;

    @Column(name = "first_name", nullable = false) // Maps to a column named 'first_name', cannot be null
    private String firstName;

    @Column(name = "last_name", nullable = false) // Maps to 'last_name', cannot be null
    private String lastName;

    @Column(name = "email", nullable = false, unique = true) // Maps to 'email', cannot be null, must be unique
    private String email;

    // You can add more fields like dateOfBirth, major, etc.
}