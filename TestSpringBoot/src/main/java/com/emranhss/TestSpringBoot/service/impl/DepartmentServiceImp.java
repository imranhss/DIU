package com.emranhss.TestSpringBoot.service.impl;

import com.emranhss.TestSpringBoot.entiy.Department;
import com.emranhss.TestSpringBoot.repository.DepartmentRepository;
import com.emranhss.TestSpringBoot.service.inr.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImp implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Optional<Department> getDepartmentById(int id) {
        return departmentRepository.findById(id);
    }

    @Override
    public Department save(Department d) {
        
        return departmentRepository.save(d);
    }

    @Override
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public void delete(int id) {
    departmentRepository.deleteById(id);
    }

    @Override
    public Department update(Department d) {
        return departmentRepository.save(d);
    }
}
