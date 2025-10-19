package com.consultorio.domain.agenda;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findByAgendaIdOrderByInicioAsc(Long agendaId);

    Optional<Consulta> findByIdAndAgendaProfissionalId(Long id, Long profissionalId);

    boolean existsByAgendaIdAndStatusNotAndIdNotAndInicioLessThanAndFimGreaterThan(
            Long agendaId,
            StatusConsulta status,
            Long id,
            LocalDateTime novoFim,
            LocalDateTime novoInicio
    );

    boolean existsByAgendaIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
            Long agendaId,
            StatusConsulta status,
            LocalDateTime novoFim,
            LocalDateTime novoInicio
    );
}
