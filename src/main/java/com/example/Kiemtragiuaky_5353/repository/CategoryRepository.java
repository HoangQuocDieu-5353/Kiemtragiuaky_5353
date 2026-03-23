package com.example.Kiemtragiuaky_5353.repository;

import com.example.Kiemtragiuaky_5353.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}