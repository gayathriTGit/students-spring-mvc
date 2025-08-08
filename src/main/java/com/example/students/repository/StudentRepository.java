package com.example.students.repository;

import com.example.students.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    List<Student> findAll();
    Optional<Student> findById(Long id);
    Student add(Student student);
    Student update(Student student);
    void deleteById(Long id);

}
