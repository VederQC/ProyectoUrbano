package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.Micro;
import com.tutransporte.backend.service.MicroService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/micros")
@CrossOrigin(origins = "*")
public class MicroController {

    private final MicroService service;

    public MicroController(MicroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Micro> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<Micro> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public Micro guardar(@RequestBody Micro micro) { return service.guardar(micro); }

    @PutMapping("/{id}")
    public Micro actualizar(@PathVariable Integer id, @RequestBody Micro micro) {
        micro.setIdMicro(id);
        return service.guardar(micro);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
