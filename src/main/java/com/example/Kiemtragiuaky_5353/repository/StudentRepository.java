package com.example.Kiemtragiuaky_5353.repository;

import com.example.Kiemtragiuaky_5353.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
}