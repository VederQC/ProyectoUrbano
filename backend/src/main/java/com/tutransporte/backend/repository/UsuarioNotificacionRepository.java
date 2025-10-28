package com.tutransporte.backend.repository;

import com.tutransporte.backend.entity.UsuarioNotificacion;
import com.tutransporte.backend.entity.UsuarioNotificacionPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioNotificacionRepository extends JpaRepository<UsuarioNotificacion, UsuarioNotificacionPK> {
}
