package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ConsultaRequestDTO(
        @Schema(description = "Identificador do paciente", example = "1")
        @NotNull(message = "O paciente é obrigatório.")
        Long pacienteId,

        @Schema(description = "Data e hora de início da consulta", example = "2024-10-01T09:00:00")
        @NotNull(message = "A data de início é obrigatória.")
        @FutureOrPresent(message = "A data de início deve ser atual ou futura.")
        LocalDateTime inicio,

        @Schema(description = "Data e hora de término da consulta", example = "2024-10-01T10:00:00")
        @NotNull(message = "A data de término é obrigatória.")
        @FutureOrPresent(message = "A data de término deve ser atual ou futura.")
        LocalDateTime fim,

        @Schema(description = "Observações adicionais registradas pelo secretário", example = "Retorno para avaliação do canal")
        String observacoes,

        @Schema(description = "Nome do secretário responsável pela marcação", example = "Ana Souza")
        @NotBlank(message = "Informe o responsável pelo agendamento.")
        String responsavelAgendamento
) {}
