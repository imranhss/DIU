package com.emranhss.TestSpringBoot.service;

import com.emranhss.TestSpringBoot.entiy.Department;
import com.emranhss.TestSpringBoot.entiy.Student;
import com.emranhss.TestSpringBoot.repository.DepartmentRepository;
import com.emranhss.TestSpringBoot.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DepartmentRepository departmentRepository;


    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(long id) {

        return Optional.of(studentRepository.findById(id).orElseThrow());
    }


    public Student save(Student student) {

        Integer departmentId = student.getDepartment().getId();

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not Found with this ID"));

        student.setDepartment(department);

        return studentRepository.save(student);
    }

    public void deleteById(long id) {
        studentRepository.deleteById(id);

    }

    public Student update(Student student) {

        return studentRepository.save(student);
    }


}
