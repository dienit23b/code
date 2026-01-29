package com.example.nguyencongdien.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.nguyencongdien.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByNameContainingIgnoreCase(String name);
}
