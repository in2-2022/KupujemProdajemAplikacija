package com.webshop.repository;

import com.webshop.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KategorijaRepository extends JpaRepository<Department, Long> {
}
