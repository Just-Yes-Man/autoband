package com.autoband.autoband.repository;

import com.autoband.autoband.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
