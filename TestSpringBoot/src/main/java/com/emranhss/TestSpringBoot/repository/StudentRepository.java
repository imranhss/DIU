package com.emranhss.TestSpringBoot.repository;

import com.emranhss.TestSpringBoot.entiy.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
