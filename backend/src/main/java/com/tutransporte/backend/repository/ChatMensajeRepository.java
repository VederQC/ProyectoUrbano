package com.tutransporte.backend.repository;



import com.tutransporte.backend.entity.ChatMensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatMensajeRepository extends JpaRepository<ChatMensaje, Integer> {
}
