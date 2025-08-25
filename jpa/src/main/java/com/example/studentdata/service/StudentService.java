package com.example.studentdata.service;

import com.example.studentdata.model.Student;
import com.example.studentdata.repositry.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marks this as a Spring service component
public class StudentService {

    @Autowired // Injects the StudentRepository
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student createStudent(Student student) {
        // You might add validation here, e.g., check for duplicate email before saving
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Student with this email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id)); // A proper custom exception would be better

        // Check if email is being changed to an existing one by another student
        if (!existingStudent.getEmail().equals(studentDetails.getEmail()) &&
                studentRepository.findByEmail(studentDetails.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already taken by another student: " + studentDetails.getEmail());
        }

        existingStudent.setFirstName(studentDetails.getFirstName());
        existingStudent.setLastName(studentDetails.getLastName());
        existingStudent.setEmail(studentDetails.getEmail());
        // Update other fields as needed
        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        // Optionally check if student exists before deleting
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}