package com.example.one2oneschoolmanag.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private Double salary;

    private Boolean isActive = true;

    private Boolean isOnLeave = false;

    @OneToOne(mappedBy = "teacher" , cascade = CascadeType.ALL)
    private Address address;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private List<Course> courses;

}
