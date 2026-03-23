package com.example.Kiemtragiuaky_5353.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;    // [cite: 15]
    private String image;   // [cite: 17]
    private int credits;    // [cite: 15]
    private String lecturer; // [cite: 16]

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category; //
}