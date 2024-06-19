package com.webshop.repository;

import com.webshop.model.Ponuda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PonudaRepository extends JpaRepository<Ponuda, Long> {

    List<Ponuda> findByOrderByCenaDesc();
    Optional<Ponuda> findTopByOrderByCenaDesc();
}
