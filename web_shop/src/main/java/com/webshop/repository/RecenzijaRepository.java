package com.webshop.repository;

import com.webshop.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecenzijaRepository extends JpaRepository<Department, Long> {
}
