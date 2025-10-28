package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.Notificacion;
import com.tutransporte.backend.service.NotificacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notificaciones")
@CrossOrigin(origins = "*")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Notificacion> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<Notificacion> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public Notificacion guardar(@RequestBody Notificacion notificacion) { return service.guardar(notificacion); }

    @PutMapping("/{id}")
    public Notificacion actualizar(@PathVariable Integer id, @RequestBody Notificacion notificacion) {
        notificacion.setIdNotificacion(id);
        return service.guardar(notificacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
