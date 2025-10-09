package com.consultorio.domain.paciente;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PacienteResponseDTO {
    private Long id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    public PacienteResponseDTO(Paciente paciente) {
        this.id = paciente.getId();
        this.nome = paciente.getNome();
        this.cpf = paciente.getCpf();
        this.telefone = paciente.getTelefone();
        this.email = paciente.getEmail();
    }
}
