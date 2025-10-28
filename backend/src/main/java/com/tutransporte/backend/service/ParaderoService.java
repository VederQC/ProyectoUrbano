package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.Paradero;
import com.tutransporte.backend.repository.ParaderoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParaderoService {

    private final ParaderoRepository paraderoRepository;

    public ParaderoService(ParaderoRepository paraderoRepository) {
        this.paraderoRepository = paraderoRepository;
    }

    public List<Paradero> listar() {
        return paraderoRepository.findAll();
    }

    public Optional<Paradero> obtenerPorId(Integer id) {
        return paraderoRepository.findById(id);
    }

    public Paradero guardar(Paradero paradero) {
        return paraderoRepository.save(paradero);
    }

    public void eliminar(Integer id) {
        paraderoRepository.deleteById(id);
    }
}