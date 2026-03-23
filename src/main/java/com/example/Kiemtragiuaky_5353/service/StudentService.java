package com.example.Kiemtragiuaky_5353.service;

import com.example.Kiemtragiuaky_5353.entity.Role;
import com.example.Kiemtragiuaky_5353.entity.Student;
import com.example.Kiemtragiuaky_5353.repository.RoleRepository;
import com.example.Kiemtragiuaky_5353.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public void register(Student student) {
        // Mã hóa mật khẩu trước khi lưu vào DB
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // Gán quyền STUDENT mặc định [cite: 30]
        Role studentRole = roleRepository.findByName("STUDENT");
        student.getRoles().add(studentRole);

        studentRepository.save(student);
    }
}