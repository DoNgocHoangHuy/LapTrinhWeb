package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // 🔍 Tìm theo tên
    public List<Student> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    // 📌 Lấy theo ID
    public Student getStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id)
                );
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public Student updateStudent(Long id, Student newStudent) {
        return repo.findById(id)
                .map(student -> {
                    student.setName(newStudent.getName());
                    student.setAge(newStudent.getAge());
                    student.setEmail(newStudent.getEmail());
                    return repo.save(student);
                })
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id)
                );
    }

    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
