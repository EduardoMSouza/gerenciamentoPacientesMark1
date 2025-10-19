package com.consultorio.domain.profissional;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profissionais")
@Tag(name = "Profissionais")
public class ProfissionalController {

    private final ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @Operation(summary = "Cadastra um novo dentista e cria sua agenda automaticamente")
    @PostMapping
    public ResponseEntity<ProfissionalResponseDTO> criarProfissional(@Valid @RequestBody ProfissionalRequestDTO dto){
        ProfissionalResponseDTO response = profissionalService.salvar(dto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Busca informações de um dentista pelo identificador")
    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDTO> buscarProfissionalPorId(@PathVariable Long id){
        return ResponseEntity.ok(profissionalService.buscarPorId(id));
    }
}