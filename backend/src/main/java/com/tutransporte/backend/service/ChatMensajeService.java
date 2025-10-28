package com.tutransporte.backend.service;

import com.tutransporte.backend.entity.ChatMensaje;
import com.tutransporte.backend.repository.ChatMensajeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ChatMensajeService {

    private final ChatMensajeRepository chatMensajeRepository;

    public ChatMensajeService(ChatMensajeRepository chatMensajeRepository) {
        this.chatMensajeRepository = chatMensajeRepository;
    }

    public List<ChatMensaje> listar() {
        return chatMensajeRepository.findAll();
    }

    public Optional<ChatMensaje> obtenerPorId(Integer id) {
        return chatMensajeRepository.findById(id);
    }

    public ChatMensaje guardar(ChatMensaje mensaje) {
        return chatMensajeRepository.save(mensaje);
    }

    public void eliminar(Integer id) {
        chatMensajeRepository.deleteById(id);
    }
}
