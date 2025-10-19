package com.consultorio.domain.profissional;

import com.consultorio.domain.agenda.AgendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfissionalService {

    private final ProfissionalRepository repository;
    private final AgendaService agendaService;

    public ProfissionalResponseDTO salvar(ProfissionalRequestDTO dto){
        if (repository.existsByCrosp(dto.getCrosp())){
            throw new IllegalArgumentException("CROSP já cadastrado");
        }

        Profissional profissional = new Profissional();
        profissional.setNome(dto.getNome());
        profissional.setCrosp(dto.getCrosp());
        profissional.setEnderecoCompleto(dto.getEnderecoCompleto());

        Profissional savedProfissional = repository.save(profissional);
        agendaService.criarAgendaSeNaoExistir(savedProfissional.getId());
        return new ProfissionalResponseDTO(savedProfissional);
    }

    public ProfissionalResponseDTO buscarPorId(Long id){
        Profissional profissional = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado!"));
        return new ProfissionalResponseDTO(profissional);
    }
}