package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.UsuarioNotificacion;
import com.tutransporte.backend.entity.UsuarioNotificacionPK;
import com.tutransporte.backend.service.UsuarioNotificacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuario-notificaciones")
@CrossOrigin(origins = "*")
public class UsuarioNotificacionController {

    private final UsuarioNotificacionService service;

    public UsuarioNotificacionController(UsuarioNotificacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioNotificacion> listar() { return service.listar(); }

    @PostMapping
    public UsuarioNotificacion guardar(@RequestBody UsuarioNotificacion relacion) { return service.guardar(relacion); }

    @DeleteMapping
    public void eliminar(@RequestBody UsuarioNotificacionPK id) { service.eliminar(id); }
}
