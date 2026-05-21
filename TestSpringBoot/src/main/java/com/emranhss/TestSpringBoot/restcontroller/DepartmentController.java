package com.emranhss.TestSpringBoot.restcontroller;


import com.emranhss.TestSpringBoot.entiy.Department;
import com.emranhss.TestSpringBoot.service.inr.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/department/")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {



        Department savedDep = departmentService.save(department);

        return new ResponseEntity<>(savedDep, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartment() {

        List<Department> list = departmentService.getAll();
        return new ResponseEntity<>(list, HttpStatus.OK);

    }

    @GetMapping("{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable("id") Integer id) {

        Department d = departmentService.getDepartmentById(id)
                .orElseThrow(
                        () -> new RuntimeException("Department Nor Found")
                );

        return ResponseEntity.ok(d);

    }


    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable("id") Integer id) {

        departmentService.delete(id);
        return ResponseEntity.ok("Departmenr Deleted");

    }

    @PutMapping("{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable("id") Integer id, @RequestBody  Department department) {

        department.setId(id);

        Department savedDep = departmentService.save(department);

        return ResponseEntity.ok(savedDep);

    }




}
