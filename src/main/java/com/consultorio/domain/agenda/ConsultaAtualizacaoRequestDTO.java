package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ConsultaAtualizacaoRequestDTO(
        @Schema(description = "Identificador do paciente", example = "2")
        @NotNull(message = "O paciente é obrigatório.")
        Long pacienteId,

        @Schema(description = "Novo horário de início", example = "2024-10-01T11:00:00")
        @NotNull(message = "Informe o horário de início.")
        @FutureOrPresent(message = "O horário de início deve ser atual ou futuro.")
        LocalDateTime inicio,

        @Schema(description = "Novo horário de término", example = "2024-10-01T12:00:00")
        @NotNull(message = "Informe o horário de término.")
        @FutureOrPresent(message = "O horário de término deve ser atual ou futuro.")
        LocalDateTime fim,

        @Schema(description = "Observações atualizadas", example = "Paciente solicitou encaixe")
        String observacoes
) {}
