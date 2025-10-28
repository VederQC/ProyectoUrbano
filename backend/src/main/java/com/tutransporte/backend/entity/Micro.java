package com.tutransporte.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "micro")
public class Micro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMicro;

    @Column(nullable = false, length = 10)
    private String placa;

    @Column(nullable = false)
    private Double latitud;

    @Column(nullable = false)
    private Double longitud;


    @ManyToOne
    @JoinColumn(name = "id_ruta", nullable = false)
    private Ruta ruta;

    @OneToMany(mappedBy = "micro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Seguimiento> seguimientos;

    // Getters y setters
}
