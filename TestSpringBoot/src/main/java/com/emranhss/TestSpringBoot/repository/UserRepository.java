package com.emranhss.TestSpringBoot.repository;

import com.emranhss.TestSpringBoot.entiy.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String email);
    boolean existsByEmail(String email);

}
