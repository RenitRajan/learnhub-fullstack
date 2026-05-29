package com.backend.ApplicationDemo.repository;

import com.backend.ApplicationDemo.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students,Integer> {
    Students findByEmail(String email);
}
