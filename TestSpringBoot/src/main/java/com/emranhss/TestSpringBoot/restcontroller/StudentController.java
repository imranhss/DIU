package com.emranhss.TestSpringBoot.restcontroller;


import com.emranhss.TestSpringBoot.entiy.Student;
import com.emranhss.TestSpringBoot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/student/")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @PostMapping()
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {

        Student savedStudent = studentService.save(student);
        return new ResponseEntity(savedStudent, HttpStatus.CREATED);

    }

    @GetMapping()
    public List<Student> getAllStudents() {
        return studentService.findAll();
    }


    @DeleteMapping("{id}")
    public void deleteStudent(@PathVariable long id) {
          studentService.deleteById(id);
    }


    @PutMapping()
    public Student updateStudent(@RequestBody Student student) {
        return studentService.update(student);
    }


}
