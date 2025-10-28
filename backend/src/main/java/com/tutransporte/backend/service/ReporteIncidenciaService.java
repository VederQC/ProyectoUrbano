package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.ReporteIncidencia;
import com.tutransporte.backend.repository.ReporteIncidenciaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReporteIncidenciaService {

    private final ReporteIncidenciaRepository reporteIncidenciaRepository;

    public ReporteIncidenciaService(ReporteIncidenciaRepository reporteIncidenciaRepository) {
        this.reporteIncidenciaRepository = reporteIncidenciaRepository;
    }

    public List<ReporteIncidencia> listar() {
        return reporteIncidenciaRepository.findAll();
    }

    public Optional<ReporteIncidencia> obtenerPorId(Integer id) {
        return reporteIncidenciaRepository.findById(id);
    }

    public ReporteIncidencia guardar(ReporteIncidencia reporte) {
        return reporteIncidenciaRepository.save(reporte);
    }

    public void eliminar(Integer id) {
        reporteIncidenciaRepository.deleteById(id);
    }
}
