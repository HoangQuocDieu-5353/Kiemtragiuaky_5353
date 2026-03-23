package com.example.Kiemtragiuaky_5353.repository;

import com.example.Kiemtragiuaky_5353.entity.Enrollment;
import com.example.Kiemtragiuaky_5353.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    // Tìm danh sách môn học của 1 sinh viên cụ thể (Câu 7)
    List<Enrollment> findByStudent(Student student);
}