package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.ReporteIncidencia;
import com.tutransporte.backend.service.ReporteIncidenciaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteIncidenciaController {

    private final ReporteIncidenciaService service;

    public ReporteIncidenciaController(ReporteIncidenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReporteIncidencia> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<ReporteIncidencia> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public ReporteIncidencia guardar(@RequestBody ReporteIncidencia reporte) { return service.guardar(reporte); }

    @PutMapping("/{id}")
    public ReporteIncidencia actualizar(@PathVariable Integer id, @RequestBody ReporteIncidencia reporte) {
        reporte.setIdReporte(id);
        return service.guardar(reporte);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
