package com.tutransporte.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @Column(nullable = false, length = 100, unique = true)
    private String correo;

    @Column(nullable = false)
    private Boolean estado;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReporteIncidencia> reportes;

    // Enum interno para rol
    public enum Rol {
        CONDUCTOR, PASAJERO, ADMIN
    }

    // Getters y setters
}
