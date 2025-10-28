package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.Paradero;
import com.tutransporte.backend.service.ParaderoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/paraderos")
@CrossOrigin(origins = "*")
public class ParaderoController {

    private final ParaderoService service;

    public ParaderoController(ParaderoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Paradero> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<Paradero> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public Paradero guardar(@RequestBody Paradero paradero) { return service.guardar(paradero); }

    @PutMapping("/{id}")
    public Paradero actualizar(@PathVariable Integer id, @RequestBody Paradero paradero) {
        paradero.setIdParadero(id);
        return service.guardar(paradero);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
