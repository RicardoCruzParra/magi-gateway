package com.nerv.magi.repository;

import com.nerv.magi.entity.Operator;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OperatorRepository extends JpaRepository<Operator, Long> {
    Optional<Operator> findByEmail(String email);
    boolean existsByEmail(String email);
}
