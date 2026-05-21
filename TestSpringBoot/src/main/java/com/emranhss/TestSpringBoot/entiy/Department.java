package com.emranhss.TestSpringBoot.entiy;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String depratmentCode;

    @OneToMany()
    private List<Student> students;


    public Department() {
    }

    public Department(Integer id, String name, String depratmentCode, List<Student> students) {
        this.id = id;
        this.name = name;
        this.depratmentCode = depratmentCode;
        this.students = students;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepratmentCode() {
        return depratmentCode;
    }

    public void setDepratmentCode(String depratmentCode) {
        this.depratmentCode = depratmentCode;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
