package com.example.studentdata.controller;

import com.example.studentdata.model.Student;
import com.example.studentdata.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Marks this as a REST controller
@RequestMapping("/api/students") // Base path for all endpoints in this controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Get all students: GET http://localhost:8080/api/students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get a student by ID: GET http://localhost:8080/api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok) // If found, return 200 OK with student data
                .orElse(ResponseEntity.notFound().build()); // If not found, return 404 Not Found
    }

    // Create a new student: POST http://localhost:8080/api/students
    // Request Body (JSON): {"firstName": "John", "lastName": "Doe", "email": "john.doe@example.com"}
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Return 201 Created status
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        try {
            Student createdStudent = studentService.createStudent(student);
            return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // Return 400 Bad Request for validation errors (e.g., duplicate email)
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Update an existing student: PUT http://localhost:8080/api/students/{id}
    // Request Body (JSON): {"firstName": "Jane", "lastName": "Doe", "email": "jane.doe@example.com"}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDetails);
            return ResponseEntity.ok(updatedStudent); // Return 200 OK with updated student
        } catch (RuntimeException e) {
            // Catches both "not found" and "email taken" errors
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND); // Or BAD_REQUEST for email taken
        }
    }

    // Delete a student: DELETE http://localhost:8080/api/students/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Return 204 No Content status
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.noContent().build(); // Return 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // Return 404 if student not found
        }
    }
}