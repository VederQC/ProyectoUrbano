package com.tutransporte.backend.repository;

import com.tutransporte.backend.entity.ReporteIncidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReporteIncidenciaRepository extends JpaRepository<ReporteIncidencia, Integer> {
}
