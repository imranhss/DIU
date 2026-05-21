package com.emranhss.TestSpringBoot.repository;


import com.emranhss.TestSpringBoot.entiy.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
