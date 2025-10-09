package com.consultorio.domain.prontuario_odontologico;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.consultorio.domain.paciente.PacienteRepository;

@Service
public class ProntuarioOdontologicoService {

    @Autowired
    private ProntuarioOdontologicoRepository repository;

    @Autowired
    private com.consultorio.domain.paciente.PacienteRepository pacienteRepository;

    @Autowired
    private com.consultorio.domain.profissional.ProfissionalRepository profissionalRepository;

    @Autowired
    private com.consultorio.domain.ficha_medica.FichaMedicaRepository fichaMedicaRepository;

    @Transactional
    public ProntuarioOdontologicoDTO save(ProntuarioOdontologicoDTO dto) {
        ProntuarioOdontologico entity = toEntity(dto);
        ProntuarioOdontologico saved = repository.save(entity);
        return toDTO(saved);
    }

    public ProntuarioOdontologicoDTO findById(Long id) {
        ProntuarioOdontologico prontuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));
        return toDTO(prontuario);
    }

    @Transactional
    public ProntuarioOdontologicoDTO update(Long id, ProntuarioOdontologicoDTO dto) {
        ProntuarioOdontologico prontuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));

        prontuario.setNumeroProntuario(dto.getNumeroProntuario());
        prontuario.setOpcaoTratamento(dto.getOpcaoTratamento());
        prontuario.setPropositosOpcao1(dto.getPropositosOpcao1());
        prontuario.setRiscosOpcao1(dto.getRiscosOpcao1());
        prontuario.setCustosOpcao1(dto.getCustosOpcao1());
        prontuario.setPropositosOpcao2(dto.getPropositosOpcao2());
        prontuario.setRiscosOpcao2(dto.getRiscosOpcao2());
        prontuario.setCustosOpcao2(dto.getCustosOpcao2());
        prontuario.setPropositosOpcao3(dto.getPropositosOpcao3());
        prontuario.setRiscosOpcao3(dto.getRiscosOpcao3());
        prontuario.setCustosOpcao3(dto.getCustosOpcao3());
        prontuario.setDataConsentimento(dto.getDataConsentimento());
        prontuario.setAssinaturaPaciente(dto.getAssinaturaPaciente());
        prontuario.setAssinaturaProfissional(dto.getAssinaturaProfissional());
        prontuario.setFichaClinica(dto.getFichaClinica());

        // Atualiza relacionamentos
        if (dto.getPacienteId() != null)
            prontuario.setPaciente(pacienteRepository.findById(dto.getPacienteId())
                    .orElseThrow(() -> new RuntimeException("Paciente não encontrado")));

        if (dto.getProfissionalId() != null)
            prontuario.setProfissional(profissionalRepository.findById(dto.getProfissionalId())
                    .orElseThrow(() -> new RuntimeException("Profissional não encontrado")));

        if (dto.getFichaMedicaId() != null)
            prontuario.setFichaMedica(fichaMedicaRepository.findById(dto.getFichaMedicaId())
                    .orElseThrow(() -> new RuntimeException("Ficha Médica não encontrada")));

        ProntuarioOdontologico updated = repository.save(prontuario);
        return toDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Prontuário não encontrado para exclusão.");
        }
        repository.deleteById(id);
    }

    // Conversões auxiliares
    private ProntuarioOdontologicoDTO toDTO(ProntuarioOdontologico entity) {
        ProntuarioOdontologicoDTO dto = new ProntuarioOdontologicoDTO();
        dto.setId(entity.getId());
        dto.setNumeroProntuario(entity.getNumeroProntuario());
        dto.setOpcaoTratamento(entity.getOpcaoTratamento());
        dto.setFichaClinica(entity.getFichaClinica());
        dto.setPropositosOpcao1(entity.getPropositosOpcao1());
        dto.setRiscosOpcao1(entity.getRiscosOpcao1());
        dto.setCustosOpcao1(entity.getCustosOpcao1());
        dto.setPropositosOpcao2(entity.getPropositosOpcao2());
        dto.setRiscosOpcao2(entity.getRiscosOpcao2());
        dto.setCustosOpcao2(entity.getCustosOpcao2());
        dto.setPropositosOpcao3(entity.getPropositosOpcao3());
        dto.setRiscosOpcao3(entity.getRiscosOpcao3());
        dto.setCustosOpcao3(entity.getCustosOpcao3());
        dto.setDataConsentimento(entity.getDataConsentimento());
        dto.setAssinaturaPaciente(entity.getAssinaturaPaciente());
        dto.setAssinaturaProfissional(entity.getAssinaturaProfissional());

        if (entity.getPaciente() != null) dto.setPacienteId(entity.getPaciente().getId());
        if (entity.getProfissional() != null) dto.setProfissionalId(entity.getProfissional().getId());
        if (entity.getFichaMedica() != null) dto.setFichaMedicaId(entity.getFichaMedica().getId());
        return dto;
    }

    private ProntuarioOdontologico toEntity(ProntuarioOdontologicoDTO dto) {
        ProntuarioOdontologico entity = new ProntuarioOdontologico();
        entity.setNumeroProntuario(dto.getNumeroProntuario());
        entity.setOpcaoTratamento(dto.getOpcaoTratamento());
        entity.setFichaClinica(dto.getFichaClinica());

        if (dto.getPacienteId() != null)
            entity.setPaciente(pacienteRepository.findById(dto.getPacienteId())
                    .orElseThrow(() -> new RuntimeException("Paciente não encontrado")));

        if (dto.getProfissionalId() != null)
            entity.setProfissional(profissionalRepository.findById(dto.getProfissionalId())
                    .orElseThrow(() -> new RuntimeException("Profissional não encontrado")));

        if (dto.getFichaMedicaId() != null)
            entity.setFichaMedica(fichaMedicaRepository.findById(dto.getFichaMedicaId())
                    .orElseThrow(() -> new RuntimeException("Ficha Médica não encontrada")));

        return entity;
    }
}
