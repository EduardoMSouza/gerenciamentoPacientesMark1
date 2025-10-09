package com.consultorio.domain.paciente;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    boolean existsByCpf(String cpf);

    List<Paciente> findByNomeContainingIgnoreCase(String nome);
    List<Paciente> findByCpf(String cpf);
    List<Paciente> findByRg(String rg);
    List<Paciente> findByEmailContainingIgnoreCase(String email);
    List<Paciente> findByDataNascimento(String dataNascimento);
}
