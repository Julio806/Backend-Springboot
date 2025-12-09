package com.coordinacioncafesystem.Repository;

import com.coordinacioncafesystem.Entity.Participantes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participantes, Long> {
}
