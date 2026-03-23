package com.example.Kiemtragiuaky_5353.repository;

import com.example.Kiemtragiuaky_5353.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    // Phục vụ Câu 8: Tìm kiếm theo tên
    Page<Course> findByNameContaining(String name, Pageable pageable);
}
