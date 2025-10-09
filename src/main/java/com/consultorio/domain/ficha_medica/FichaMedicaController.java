package com.consultorio.domain.ficha_medica;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fichas-medicas")
public class FichaMedicaController {

    @Autowired
    private FichaMedicaService service;

    @PostMapping
    public ResponseEntity<FichaMedicaResponseDTO> criar(@Valid @RequestBody FichaMedicaRequestDTO dto) {
        FichaMedica fichaMedica = new FichaMedica(dto.getQueixaPrincipal(), dto.getPaciente());
        // Mapeia os campos do DTO para a entidade (simplificado)
        fichaMedica.setTomandoMedicamento(dto.isTomandoMedicamento());
        fichaMedica.setMedicamentosPosologia(dto.getMedicamentosPosologia());
        fichaMedica.setTemAlergia(dto.isTemAlergia());
        fichaMedica.setTipoAlergia(dto.getTipoAlergia());
        fichaMedica.setPressao(dto.getPressao());
        // ... (continue mapeando os outros campos)
        fichaMedica.setLocalizacaoQueixa1(dto.getLocalizacaoQueixa1());
        fichaMedica.setSaudeGeral(dto.getSaudeGeral());
        fichaMedica.setCondicoesDentarias(dto.getCondicoesDentarias());

        FichaMedica fichaSalva = service.salvar(fichaMedica);
        return ResponseEntity.ok(new FichaMedicaResponseDTO(fichaSalva));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FichaMedicaResponseDTO> buscarPorId(@PathVariable Long id) {
        FichaMedica fichaMedica = service.buscarPorId(id);
        return ResponseEntity.ok(new FichaMedicaResponseDTO(fichaMedica));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<FichaMedicaResponseDTO>> buscarPorPacienteId(@PathVariable Long pacienteId) {
        List<FichaMedica> fichas = service.buscarPorPacienteId(pacienteId);
        List<FichaMedicaResponseDTO> response = fichas.stream()
                .map(FichaMedicaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}