package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.Seguimiento;
import com.tutransporte.backend.service.SeguimientoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/seguimientos")
@CrossOrigin(origins = "*")
public class SeguimientoController {

    private final SeguimientoService service;

    public SeguimientoController(SeguimientoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Seguimiento> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<Seguimiento> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public Seguimiento guardar(@RequestBody Seguimiento seguimiento) { return service.guardar(seguimiento); }

    @PutMapping("/{id}")
    public Seguimiento actualizar(@PathVariable Integer id, @RequestBody Seguimiento seguimiento) {
        seguimiento.setIdSeguimiento(id);
        return service.guardar(seguimiento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
