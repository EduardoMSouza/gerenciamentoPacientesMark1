package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record AtualizarStatusConsultaRequestDTO(
        @Schema(description = "Novo status da consulta", example = "CONFIRMADA")
        @NotNull(message = "O status é obrigatório.")
        StatusConsulta status
) {}
