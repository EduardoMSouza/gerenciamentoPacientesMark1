package com.consultorio.domain.profissional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ProfissionalService {

   @Autowired
    private ProfissionalRepository repository;

   public ProfissionalResponseDTO salvar(ProfissionalRequestDTO dto){
       //verificar se já existe o crosp já cadastrado
       if (repository.existsByCrosp(dto.getCrosp())){
           throw new IllegalArgumentException("CROSP já cadastrado");
       }

       //adiciona os dados do requestDto ao objeto profissional
       Profissional profissional = new Profissional();
       profissional.setNome(dto.getNome());
       profissional.setCrosp(dto.getCrosp());
       profissional.setEnderecoCompleto(dto.getEnderecoCompleto());

       Profissional savedProfissioal = repository.save(profissional);
       return new ProfissionalResponseDTO(savedProfissioal);
   }

   //buscar pelo id
    public ProfissionalResponseDTO buscarPorId(Long id){
       Profissional profissional = repository.findById(id)
               .orElseThrow(() -> new RuntimeException("Profissional não encontrado!"));
       return new ProfissionalResponseDTO(profissional);
    }

}