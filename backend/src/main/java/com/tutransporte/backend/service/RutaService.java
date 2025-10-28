package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.Ruta;
import com.tutransporte.backend.repository.RutaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RutaService {

    private final RutaRepository rutaRepository;

    public RutaService(RutaRepository rutaRepository) {
        this.rutaRepository = rutaRepository;
    }

    // Listar todas las rutas
    public List<Ruta> listar() {
        return rutaRepository.findAll();
    }

    // 🔹 ESTE ES EL QUE FALTABA
    public Optional<Ruta> obtenerPorId(Integer id) {
        return rutaRepository.findById(id);
    }

    // Guardar una ruta
    public Ruta guardar(Ruta ruta) {
        return rutaRepository.save(ruta);
    }

    // Eliminar una ruta
    public void eliminar(Integer id) {
        rutaRepository.deleteById(id);
    }
}
