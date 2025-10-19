package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class AgendaResponseDTO {

    @Schema(description = "Identificador da agenda", example = "3")
    private Long id;

    @Schema(description = "Identificador do dentista", example = "1")
    private Long profissionalId;

    @Schema(description = "Nome do dentista", example = "Dr. Danillo Marinho")
    private String profissionalNome;

    @Schema(description = "Consultas agendadas")
    private List<ConsultaResponseDTO> consultas;

    public AgendaResponseDTO(Agenda agenda, List<ConsultaResponseDTO> consultas) {
        this.id = agenda.getId();
        this.profissionalId = agenda.getProfissional().getId();
        this.profissionalNome = agenda.getProfissional().getNome();
        this.consultas = consultas;
    }
}
