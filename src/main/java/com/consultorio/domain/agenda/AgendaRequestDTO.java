package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AgendaRequestDTO {

    @Schema(description = "Identificador do dentista responsável pela agenda", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "O dentista responsável é obrigatório.")
    private Long profissionalId;
}
