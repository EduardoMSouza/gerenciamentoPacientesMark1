package com.consultorio.domain.paciente;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PacienteResponseDTO {

    @Schema(description = "Identificador único do paciente", example = "1")
    private Long id;

    @Schema(description = "Nome completo do paciente", example = "Maria Oliveira")
    private String nome;

    @Schema(description = "CPF do paciente", example = "123.456.789-00")
    private String cpf;

    @Schema(description = "Data de nascimento", example = "15/05/1985")
    private String dataNascimento;

    @Schema(description = "Telefone principal", example = "(81) 3333-4444")
    private String telefone;

    @Schema(description = "Celular", example = "(81) 91234-5678")
    private String celular;

    @Schema(description = "E-mail de contato", example = "maria.oliveira@email.com")
    private String email;

    @Schema(description = "Convênio odontológico", example = "Amil")
    private String convenio;

    @Schema(description = "Nome do responsável", example = "Carlos Oliveira")
    private String responsavelNome;

    public PacienteResponseDTO(Paciente paciente) {
        this.id = paciente.getId();
        this.nome = paciente.getNome();
        this.cpf = paciente.getCpf();
        this.dataNascimento = paciente.getDataNascimento();
        this.telefone = paciente.getTelefone();
        this.celular = paciente.getCelular();
        this.email = paciente.getEmail();
        this.convenio = paciente.getConvenio();
        this.responsavelNome = paciente.getResponsavelNome();
    }
}
