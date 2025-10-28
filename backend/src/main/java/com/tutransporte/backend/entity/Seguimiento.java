package com.tutransporte.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "seguimiento")
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSeguimiento;

    @ManyToOne
    @JoinColumn(name = "id_micro", nullable = false)
    private Micro micro;

    @Column(nullable = false)
    private LocalDateTime horaActual;

    @Column(nullable = false)
    private Double latitud;

    @Column(nullable = false)
    private Double longitud;

    @Column(nullable = false)
    private Double velocidad; // antes DECIMAL(5,2)


    // Getters y setters
}
