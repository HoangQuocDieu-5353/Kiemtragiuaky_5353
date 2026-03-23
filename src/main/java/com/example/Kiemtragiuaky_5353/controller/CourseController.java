package com.example.Kiemtragiuaky_5353.controller;

import com.example.Kiemtragiuaky_5353.entity.*;
import com.example.Kiemtragiuaky_5353.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDateTime;

@Controller
public class CourseController {

    @Autowired private CourseRepository courseRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private EnrollmentRepository enrollmentRepository;

    // Xử lý đăng ký (Câu 6)
    @GetMapping("/enroll/{id}")
    public String enroll(@PathVariable Long id, Authentication auth) {
        // Lấy thông tin sinh viên đang đăng nhập
        Student student = studentRepository.findByUsername(auth.getName()).orElseThrow();
        Course course = courseRepository.findById(id).orElseThrow();

        // Lưu vào bảng Enrollment
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnroll_date(LocalDateTime.now());

        enrollmentRepository.save(enrollment);
        return "redirect:/my-courses"; // Đăng ký xong thì chuyển sang trang danh sách đã chọn
    }

    // Hiển thị danh sách môn đã chọn (Câu 7)
    @GetMapping("/my-courses")
    public String myCourses(Model model, Authentication auth) {
        Student student = studentRepository.findByUsername(auth.getName()).orElseThrow();
        model.addAttribute("enrollments", enrollmentRepository.findByStudent(student));
        return "my-courses";
    }
}