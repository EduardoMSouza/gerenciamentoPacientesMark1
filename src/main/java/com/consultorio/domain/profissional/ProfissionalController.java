package com.consultorio.domain.profissional;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profissionais")
public class ProfissionalController {

    @Autowired
    private ProfissionalService profissionalService;

    //cria o profissional
    @PostMapping
    public ResponseEntity<ProfissionalResponseDTO> criarProfissional(@Valid @RequestBody ProfissionalRequestDTO dto){
        ProfissionalResponseDTO response = profissionalService.salvar(dto);
        return ResponseEntity.ok(response);
    }

    //busca pelo id dele
    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDTO> buscarProfissionalPorId(@PathVariable Long id){
        return ResponseEntity.ok(profissionalService.buscarPorId(id));
    }
}