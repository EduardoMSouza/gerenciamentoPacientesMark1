package com.consultorio.domain.paciente;

import com.consultorio.domain.paciente.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    // 📌 CRUD
    @PostMapping
    public ResponseEntity<PacienteResponseDTO> criar(@RequestBody PacienteRequestDTO dto) {
        return ResponseEntity.ok(service.criarPaciente(dto));
    }

    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> atualizar(@PathVariable Long id, @RequestBody PacienteRequestDTO dto) {
        return ResponseEntity.ok(service.atualizarPaciente(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletarPaciente(id);
        return ResponseEntity.noContent().build();
    }

    // 🔍 BUSCAS PERSONALIZADAS

    @GetMapping("/buscar/nome")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(service.buscarPorNome(nome));
    }

    @GetMapping("/buscar/cpf")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorCpf(@RequestParam String cpf) {
        return ResponseEntity.ok(service.buscarPorCpf(cpf));
    }

    @GetMapping("/buscar/rg")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorRg(@RequestParam String rg) {
        return ResponseEntity.ok(service.buscarPorRg(rg));
    }

    @GetMapping("/buscar/email")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.buscarPorEmail(email));
    }

    @GetMapping("/buscar/data-nascimento")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorDataNascimento(@RequestParam String data) {
        return ResponseEntity.ok(service.buscarPorDataNascimento(data));
    }
}
