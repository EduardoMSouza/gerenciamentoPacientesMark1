package com.consultorio.domain.ficha_medica;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FichaMedicaResponseDTO {

    FichaMedica fichaMedica;

    private Long id;
    private String queixaPrincipal;
    private String dataCriacao;
    private String medicamentosPosologia;
    private FichaMedica.PressaoArterial pressao;
    private List<String> localizacaoQueixa1;

    public FichaMedicaResponseDTO(FichaMedica fichaMedica) {
        this.id = fichaMedica.getId();
        this.queixaPrincipal = fichaMedica.getQueixaPrincipal();
        this.dataCriacao = fichaMedica.getDataCriacao();
        this.medicamentosPosologia = fichaMedica.getMedicamentosPosologia();
        this.pressao = fichaMedica.getPressao();
        this.localizacaoQueixa1 = fichaMedica.getLocalizacaoQueixa1();
    }
}