package com.coordinacioncafesystem.Entity;


import jakarta.persistence.*;

@Entity
@Table(name = "participantes")
public class Participantes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo; // INVESTIGADOR, DOCENTE, ESTUDIANTE, RESIDENTE, SERVICIO_SOCIAL
    private String correo;
    private String telefono;

    // Cada participante pertenece a un tecnológico
    @ManyToOne
    @JoinColumn(name = "tecnologico_id")
    private Organizacion tecnologico;

    public Participantes() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Organizacion getTecnologico() { return tecnologico; }
    public void setTecnologico(Organizacion tecnologico) { this.tecnologico = tecnologico; }
}
