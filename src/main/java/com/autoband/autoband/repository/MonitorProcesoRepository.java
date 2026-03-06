package com.autoband.autoband.repository;

import com.autoband.autoband.model.MonitorProceso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitorProcesoRepository extends JpaRepository<MonitorProceso, Long> {
    Page<MonitorProceso> findAllByActivo(Boolean activo, Pageable pageable);
}
