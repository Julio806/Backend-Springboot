package com.coordinacioncafesystem.Service;

import com.coordinacioncafesystem.Entity.Eventos;
import com.coordinacioncafesystem.Repository.EventosRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EventoServiceImpl implements EventoService {

    private final EventosRepository eventosRepository;

    public EventoServiceImpl(EventosRepository eventosRepository) {
        this.eventosRepository = eventosRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Eventos> listarTodos() {
        return eventosRepository.findAllByOrderByFechaInicioDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Eventos> buscarPorId(Long id) {
        return eventosRepository.findById(id);
    }

    @Override
    public Eventos crear(Eventos evento) {
        return eventosRepository.save(evento);
    }

    @Override
    public Eventos actualizar(Long id, Eventos evento) {
        return eventosRepository.findById(id)
                .map(existente -> {
                    existente.setNombre(evento.getNombre());
                    existente.setDescripcion(evento.getDescripcion());
                    existente.setFechaInicio(evento.getFechaInicio());
                    existente.setFechaFin(evento.getFechaFin());
                    existente.setLugar(evento.getLugar());
                    existente.setTipo(evento.getTipo());
                    return eventosRepository.save(existente);
                })
                .orElseThrow(() -> new RuntimeException("Evento no encontrado con id " + id));
    }

    @Override
    public void eliminar(Long id) {
        if (!eventosRepository.existsById(id)) {
            throw new RuntimeException("Evento no encontrado con id " + id);
        }
        eventosRepository.deleteById(id);
    }

    // === Público ===
    @Override
    @Transactional(readOnly = true)
    public List<Eventos> listarPublicos() {
        return eventosRepository.findAllByOrderByFechaInicioDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Eventos> listarProximos() {
        Date hoy = new Date();
        return eventosRepository.findByFechaFinAfterOrderByFechaInicioAsc(hoy);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Eventos> listarUltimosTres() {
        return eventosRepository.findTop3ByOrderByFechaInicioDesc();
    }
}
