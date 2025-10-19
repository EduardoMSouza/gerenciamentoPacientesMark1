package com.consultorio.domain.paciente;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@Tag(name = "Pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @Operation(summary = "Cria um novo cadastro de paciente")
    @PostMapping
    public ResponseEntity<PacienteResponseDTO> criar(@Valid @RequestBody PacienteRequestDTO dto) {
        return ResponseEntity.ok(service.criarPaciente(dto));
    }

    @Operation(summary = "Lista todos os pacientes cadastrados")
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @Operation(summary = "Busca um paciente pelo identificador")
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Operation(summary = "Atualiza as informações de um paciente")
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody PacienteRequestDTO dto) {
        return ResponseEntity.ok(service.atualizarPaciente(id, dto));
    }

    @Operation(summary = "Remove um paciente do cadastro")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletarPaciente(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Busca pacientes pelo nome")
    @GetMapping("/buscar/nome")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(service.buscarPorNome(nome));
    }

    @Operation(summary = "Busca pacientes pelo CPF")
    @GetMapping("/buscar/cpf")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorCpf(@RequestParam String cpf) {
        return ResponseEntity.ok(service.buscarPorCpf(cpf));
    }

    @Operation(summary = "Busca pacientes pelo RG")
    @GetMapping("/buscar/rg")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorRg(@RequestParam String rg) {
        return ResponseEntity.ok(service.buscarPorRg(rg));
    }

    @Operation(summary = "Busca pacientes pelo e-mail")
    @GetMapping("/buscar/email")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.buscarPorEmail(email));
    }

    @Operation(summary = "Busca pacientes pela data de nascimento")
    @GetMapping("/buscar/data-nascimento")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPorDataNascimento(@RequestParam String data) {
        return ResponseEntity.ok(service.buscarPorDataNascimento(data));
    }
}
