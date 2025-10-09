package com.consultorio.domain.ficha_medica;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FichaMedicaRepository extends JpaRepository<FichaMedica, Long> {

    @Query("SELECT fm FROM FichaMedica fm WHERE fm.paciente.id = :pacienteId")
    List<FichaMedica> findByPacienteId(@Param("pacienteId") Long pacienteId);
}