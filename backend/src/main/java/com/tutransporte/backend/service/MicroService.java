package com.tutransporte.backend.service;


import com.tutransporte.backend.entity.Micro;
import com.tutransporte.backend.repository.MicroRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MicroService {

    private final MicroRepository microRepository;

    public MicroService(MicroRepository microRepository) {
        this.microRepository = microRepository;
    }

    public List<Micro> listar() {
        return microRepository.findAll();
    }

    public Optional<Micro> obtenerPorId(Integer id) {
        return microRepository.findById(id);
    }

    public Micro guardar(Micro micro) {
        return microRepository.save(micro);
    }

    public void eliminar(Integer id) {
        microRepository.deleteById(id);
    }
}
