package com.coordinacioncafesystem.Controller;

import com.coordinacioncafesystem.Entity.Eventos;
import com.coordinacioncafesystem.Service.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")

public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    // LISTAR TODOS (coordinador)
    @GetMapping
    public List<Eventos> listarTodos() {
        return eventoService.listarTodos();
    }

    // OBTENER POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Eventos> obtenerPorId(@PathVariable Long id) {
        return eventoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREAR
    @PostMapping
    public ResponseEntity<Eventos> crear(@RequestBody Eventos evento) {
        Eventos guardado = eventoService.crear(evento);
        return ResponseEntity.ok(guardado);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Eventos> actualizar(@PathVariable Long id,
                                              @RequestBody Eventos evento) {
        try {
            Eventos actualizado = eventoService.actualizar(id, evento);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            eventoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
