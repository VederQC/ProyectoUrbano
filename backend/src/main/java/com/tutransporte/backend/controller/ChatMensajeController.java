package com.tutransporte.backend.controller;

import com.tutransporte.backend.entity.ChatMensaje;
import com.tutransporte.backend.service.ChatMensajeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mensajes")
@CrossOrigin(origins = "*")
public class ChatMensajeController {

    private final ChatMensajeService service;

    public ChatMensajeController(ChatMensajeService service) {
        this.service = service;
    }

    @GetMapping
    public List<ChatMensaje> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Optional<ChatMensaje> obtenerPorId(@PathVariable Integer id) { return service.obtenerPorId(id); }

    @PostMapping
    public ChatMensaje guardar(@RequestBody ChatMensaje mensaje) { return service.guardar(mensaje); }

    @PutMapping("/{id}")
    public ChatMensaje actualizar(@PathVariable Integer id, @RequestBody ChatMensaje mensaje) {
        mensaje.setIdMensaje(id);
        return service.guardar(mensaje);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) { service.eliminar(id); }
}
