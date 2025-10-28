package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.Seguimiento;
import com.tutransporte.backend.repository.SeguimientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SeguimientoService {

    private final SeguimientoRepository seguimientoRepository;

    public SeguimientoService(SeguimientoRepository seguimientoRepository) {
        this.seguimientoRepository = seguimientoRepository;
    }

    public List<Seguimiento> listar() {
        return seguimientoRepository.findAll();
    }

    public Optional<Seguimiento> obtenerPorId(Integer id) {
        return seguimientoRepository.findById(id);
    }

    public Seguimiento guardar(Seguimiento seguimiento) {
        return seguimientoRepository.save(seguimiento);
    }

    public void eliminar(Integer id) {
        seguimientoRepository.deleteById(id);
    }
}
