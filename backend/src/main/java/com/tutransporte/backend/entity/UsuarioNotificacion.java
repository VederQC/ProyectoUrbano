package com.tutransporte.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario_notificacion")
@IdClass(UsuarioNotificacionPK.class)
public class UsuarioNotificacion {

    @Id
    @ManyToOne
    @JoinColumn(name = "id_notificacion")
    private Notificacion notificacion;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(nullable = false)
    private Boolean leido;

    // Getters y setters
}
