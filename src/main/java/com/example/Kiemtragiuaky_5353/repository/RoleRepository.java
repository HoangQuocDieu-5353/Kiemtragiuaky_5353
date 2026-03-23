package com.example.Kiemtragiuaky_5353.repository;

import com.example.Kiemtragiuaky_5353.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    // Tìm kiếm quyền theo tên (STUDENT hoặc ADMIN)
    Role findByName(String name);
}