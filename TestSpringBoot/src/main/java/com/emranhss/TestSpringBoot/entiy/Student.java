package com.emranhss.TestSpringBoot.entiy;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "studnets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true)
    private String cellNo;
    @Column(unique=true)
    private String email;
    private int age;
    private String address;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;


}
