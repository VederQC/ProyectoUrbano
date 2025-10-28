package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.UsuarioNotificacion;
import com.tutransporte.backend.entity.UsuarioNotificacionPK;
import com.tutransporte.backend.repository.UsuarioNotificacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioNotificacionService {

    private final UsuarioNotificacionRepository usuarioNotificacionRepository;

    public UsuarioNotificacionService(UsuarioNotificacionRepository usuarioNotificacionRepository) {
        this.usuarioNotificacionRepository = usuarioNotificacionRepository;
    }

    public List<UsuarioNotificacion> listar() {
        return usuarioNotificacionRepository.findAll();
    }

    public Optional<UsuarioNotificacion> obtenerPorId(UsuarioNotificacionPK id) {
        return usuarioNotificacionRepository.findById(id);
    }

    public UsuarioNotificacion guardar(UsuarioNotificacion relacion) {
        return usuarioNotificacionRepository.save(relacion);
    }

    public void eliminar(UsuarioNotificacionPK id) {
        usuarioNotificacionRepository.deleteById(id);
    }
}
