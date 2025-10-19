package com.consultorio.domain.agenda;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AgendaRepository extends JpaRepository<Agenda, Long> {

    boolean existsByProfissionalId(Long profissionalId);

    Optional<Agenda> findByProfissionalId(Long profissionalId);

    @EntityGraph(attributePaths = {"profissional"})
    List<Agenda> findAll();
}
