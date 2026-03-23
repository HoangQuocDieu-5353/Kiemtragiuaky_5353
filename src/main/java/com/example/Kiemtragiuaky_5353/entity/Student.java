
package com.example.Kiemtragiuaky_5353.entity;

import jakarta.persistence.*;
        import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long student_id;

    private String username;
    private String password;
    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "student_role", // Tên bảng trung gian [cite: 8]
            joinColumns = @JoinColumn(name = "student_id"), // Khóa ngoại trỏ tới Student [cite: 8]
            inverseJoinColumns = @JoinColumn(name = "role_id") // Khóa ngoại trỏ tới Role [cite: 8]
    )
    private Set<Role> roles = new HashSet<>();
}