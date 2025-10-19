package com.consultorio.domain.agenda;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendas")
@Tag(name = "Agendas")
public class AgendaController {

    private final AgendaService agendaService;

    public AgendaController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }

    @Operation(summary = "Cria uma agenda para o dentista informado")
    @PostMapping
    public ResponseEntity<AgendaResponseDTO> criarAgenda(@Valid @RequestBody AgendaRequestDTO request) {
        return ResponseEntity.ok(agendaService.criarAgenda(request));
    }

    @Operation(summary = "Lista todas as agendas cadastradas")
    @GetMapping
    public ResponseEntity<List<AgendaResponseDTO>> listarAgendas() {
        return ResponseEntity.ok(agendaService.listarAgendas());
    }

    @Operation(summary = "Busca a agenda de um dentista específico")
    @GetMapping("/{profissionalId}")
    public ResponseEntity<AgendaResponseDTO> buscarPorProfissional(@PathVariable Long profissionalId) {
        return ResponseEntity.ok(agendaService.buscarAgendaPorProfissional(profissionalId));
    }

    @Operation(summary = "Lista todas as consultas da agenda do dentista")
    @GetMapping("/{profissionalId}/consultas")
    public ResponseEntity<List<ConsultaResponseDTO>> listarConsultas(@PathVariable Long profissionalId) {
        return ResponseEntity.ok(agendaService.listarConsultas(profissionalId));
    }

    @Operation(summary = "Agenda uma nova consulta para o dentista")
    @PostMapping("/{profissionalId}/consultas")
    public ResponseEntity<ConsultaResponseDTO> agendarConsulta(@PathVariable Long profissionalId,
                                                               @Valid @RequestBody ConsultaRequestDTO request) {
        return ResponseEntity.ok(agendaService.agendarConsulta(profissionalId, request));
    }

    @Operation(summary = "Atualiza os dados de uma consulta existente")
    @PutMapping("/{profissionalId}/consultas/{consultaId}")
    public ResponseEntity<ConsultaResponseDTO> atualizarConsulta(@PathVariable Long profissionalId,
                                                                  @PathVariable Long consultaId,
                                                                  @Valid @RequestBody ConsultaAtualizacaoRequestDTO request) {
        return ResponseEntity.ok(agendaService.atualizarConsulta(profissionalId, consultaId, request));
    }

    @Operation(summary = "Atualiza o status da consulta")
    @PatchMapping("/{profissionalId}/consultas/{consultaId}/status")
    public ResponseEntity<ConsultaResponseDTO> atualizarStatus(@PathVariable Long profissionalId,
                                                                @PathVariable Long consultaId,
                                                                @Valid @RequestBody AtualizarStatusConsultaRequestDTO request) {
        return ResponseEntity.ok(agendaService.atualizarStatusConsulta(profissionalId, consultaId, request));
    }
}
