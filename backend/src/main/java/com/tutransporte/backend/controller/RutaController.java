package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.Ruta;
import com.tutransporte.backend.service.RutaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rutas")
@CrossOrigin(origins = "*")
public class RutaController {

    private final RutaService service;

    public RutaController(RutaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ruta> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<Ruta> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public Ruta guardar(@RequestBody Ruta ruta) { return service.guardar(ruta); }

    @PutMapping("/{id}")
    public Ruta actualizar(@PathVariable Integer id, @RequestBody Ruta ruta) {
        ruta.setIdRuta(id);
        return service.guardar(ruta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
