package com.consultorio.domain.prontuario_odontologico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prontuarios")
public class ProntuarioOdontologicoController {

    @Autowired
    private ProntuarioOdontologicoService service;

    @PostMapping
    public ResponseEntity<ProntuarioOdontologicoDTO> create(@RequestBody ProntuarioOdontologicoDTO dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProntuarioOdontologicoDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProntuarioOdontologicoDTO> update(@PathVariable Long id, @RequestBody ProntuarioOdontologicoDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
