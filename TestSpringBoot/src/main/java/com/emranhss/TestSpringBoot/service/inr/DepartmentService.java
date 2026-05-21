package com.emranhss.TestSpringBoot.service.inr;


import com.emranhss.TestSpringBoot.entiy.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    Optional<Department> getDepartmentById(int id);
    Department save(Department d);
    List<Department>  getAll();
    void delete(int id);
    Department update(Department d);

}
