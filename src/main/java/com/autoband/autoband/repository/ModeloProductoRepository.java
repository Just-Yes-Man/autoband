package com.autoband.autoband.repository;

import com.autoband.autoband.model.ModeloProducto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeloProductoRepository extends JpaRepository<ModeloProducto, Long> {
    boolean existsByTipoIgnoreCase(String tipo);

    boolean existsByQrIgnoreCase(String qr);

    Page<ModeloProducto> findAllByActivo(Boolean activo, Pageable pageable);
}
