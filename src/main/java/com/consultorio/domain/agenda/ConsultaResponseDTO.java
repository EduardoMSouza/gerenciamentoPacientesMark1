package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ConsultaResponseDTO {

    @Schema(description = "Identificador único da consulta", example = "10")
    private Long id;

    @Schema(description = "Identificador do paciente", example = "5")
    private Long pacienteId;

    @Schema(description = "Nome do paciente", example = "Maria Oliveira")
    private String pacienteNome;

    @Schema(description = "Data e hora de início da consulta", example = "2024-10-01T09:00:00")
    private LocalDateTime inicio;

    @Schema(description = "Data e hora de término da consulta", example = "2024-10-01T10:00:00")
    private LocalDateTime fim;

    @Schema(description = "Situação atual da consulta")
    private StatusConsulta status;

    @Schema(description = "Observações registradas", example = "Paciente solicitou avaliação de ortodontia")
    private String observacoes;

    @Schema(description = "Secretário responsável pela marcação", example = "Ana Souza")
    private String responsavelAgendamento;

    public ConsultaResponseDTO(Consulta consulta) {
        this.id = consulta.getId();
        this.pacienteId = consulta.getPaciente().getId();
        this.pacienteNome = consulta.getPaciente().getNome();
        this.inicio = consulta.getInicio();
        this.fim = consulta.getFim();
        this.status = consulta.getStatus();
        this.observacoes = consulta.getObservacoes();
        this.responsavelAgendamento = consulta.getResponsavelAgendamento();
    }
}
