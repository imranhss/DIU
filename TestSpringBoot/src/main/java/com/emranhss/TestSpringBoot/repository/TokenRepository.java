package com.emranhss.TestSpringBoot.repository;

import com.emranhss.TestSpringBoot.entiy.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findAllByToken(String token);

    void deleteAllByCreatedBefore(Instant cutoff);

    @Query("""
    SELECT t from Token t where t.user.id = :userId
    and t.revoked = false 
""")
    List<Token> findAllValiedTokensByUser(@Param("userId") Long userId);



}
