package com.coordinacioncafesystem.Entity;

import jakarta.persistence.*;
import jakarta.persistence.Id;

@Entity
@Table(name = "Apoyo")


public class Apoyos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_apoyo;

    @Column(nullable = false)
    private String tipo_apoyo;

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    private String fecha_otorgado;

    @ManyToOne
    @JoinColumn(name = "id_gobierno")
    private Gobierno gobierno;

    @ManyToOne
    @JoinColumn(name = "id_productor")
    private Productores productores;

    @ManyToOne
    @JoinColumn(name = "id_tecnologico")
    private Tecnologicos tecnologicos;




}
