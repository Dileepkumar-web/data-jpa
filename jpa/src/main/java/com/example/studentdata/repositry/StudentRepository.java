package com.example.studentdata.repositry;

import com.example.studentdata.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository // Marks this as a Spring component for data access
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository provides: save(), findById(), findAll(), deleteById(), etc.

    // You can also define custom query methods based on naming conventions:
    Optional<Student> findByEmail(String email);
    List<Student> findByLastNameContaining(String lastName);
}