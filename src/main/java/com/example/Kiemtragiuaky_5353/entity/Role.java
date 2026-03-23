package com.example.Kiemtragiuaky_5353.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long role_id; //

    private String name; // Gồm ADMIN hoặc STUDENT
}