package com.coordinacioncafesystem.Service;

import com.coordinacioncafesystem.Entity.Eventos;

import java.util.List;
import java.util.Optional;

public interface EventoService {

    // === Coordinador (privado) ===
    List<Eventos> listarTodos();

    Optional<Eventos> buscarPorId(Long id);

    Eventos crear(Eventos evento);

    Eventos actualizar(Long id, Eventos evento);

    void eliminar(Long id);

    // === Público ===
    List<Eventos> listarPublicos();          // todos ordenados
    List<Eventos> listarProximos();          // fecha_fin >= hoy
    List<Eventos> listarUltimosTres();       // últimos 3 para el home
}
