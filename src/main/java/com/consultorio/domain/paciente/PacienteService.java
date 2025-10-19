package com.consultorio.domain.paciente;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public PacienteResponseDTO criarPaciente(PacienteRequestDTO dto) {
        if (repository.existsByCpf(dto.getCpf())) {
            throw new IllegalArgumentException("Já existe um paciente com este CPF.");
        }

        Paciente paciente = new Paciente();
        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setRg(dto.getRg());
        paciente.setDataNascimento(dto.getDataNascimento());
        paciente.setSexo(dto.getSexo());
        paciente.setNaturalidade(dto.getNaturalidade());
        paciente.setNacionalidade(dto.getNacionalidade());
        paciente.setEstadoCivil(dto.getEstadoCivil());
        paciente.setTelefone(dto.getTelefone());
        paciente.setCelular(dto.getCelular());
        paciente.setEmail(dto.getEmail());
        paciente.setEnderecoResidencial(dto.getEnderecoResidencial());
        paciente.setEnderecoProfissional(dto.getEnderecoProfissional());
        paciente.setProfissao(dto.getProfissao());
        paciente.setConvenio(dto.getConvenio());
        paciente.setNumeroInscricaoConvenio(dto.getNumeroInscricaoConvenio());
        paciente.setResponsavelNome(dto.getResponsavelNome());
        paciente.setResponsavelRg(dto.getResponsavelRg());
        paciente.setResponsavelCpf(dto.getResponsavelCpf());
        paciente.setResponsavelTelefone(dto.getResponsavelTelefone());
        paciente.setResponsavelCelular(dto.getResponsavelCelular());
        paciente.setResponsavelEmail(dto.getResponsavelEmail());
        paciente.setResponsavelEstadoCivil(dto.getResponsavelEstadoCivil());
        paciente.setIndicadoPor(dto.getIndicadoPor());
        paciente.setCirurgiaoDentistaAnterior(dto.getCirurgiaoDentistaAnterior());
        paciente.setDataAtendimentoAnterior(dto.getDataAtendimentoAnterior());
        paciente.setConjugeNome(dto.getConjugeNome());
        paciente.setConjugeRg(dto.getConjugeRg());
        paciente.setConjugeCpf(dto.getConjugeCpf());
        paciente.setConjugeTelefone(dto.getConjugeTelefone());
        paciente.setConjugeCelular(dto.getConjugeCelular());
        paciente.setConjugeEmail(dto.getConjugeEmail());

        repository.save(paciente);
        return new PacienteResponseDTO(paciente);
    }

    public List<PacienteResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public PacienteResponseDTO buscarPorId(Long id) {
        Paciente paciente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado com o ID: " + id));
        return new PacienteResponseDTO(paciente);
    }

    @Transactional
    public PacienteResponseDTO atualizarPaciente(Long id, PacienteRequestDTO dto) {
        Paciente paciente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado com o ID: " + id));

        paciente.setNome(dto.getNome());
        paciente.setCpf(dto.getCpf());
        paciente.setRg(dto.getRg());
        paciente.setDataNascimento(dto.getDataNascimento());
        paciente.setSexo(dto.getSexo());
        paciente.setNaturalidade(dto.getNaturalidade());
        paciente.setNacionalidade(dto.getNacionalidade());
        paciente.setEstadoCivil(dto.getEstadoCivil());
        paciente.setTelefone(dto.getTelefone());
        paciente.setCelular(dto.getCelular());
        paciente.setEmail(dto.getEmail());
        paciente.setEnderecoResidencial(dto.getEnderecoResidencial());
        paciente.setEnderecoProfissional(dto.getEnderecoProfissional());
        paciente.setProfissao(dto.getProfissao());
        paciente.setConvenio(dto.getConvenio());
        paciente.setNumeroInscricaoConvenio(dto.getNumeroInscricaoConvenio());
        paciente.setResponsavelNome(dto.getResponsavelNome());
        paciente.setResponsavelRg(dto.getResponsavelRg());
        paciente.setResponsavelCpf(dto.getResponsavelCpf());
        paciente.setResponsavelTelefone(dto.getResponsavelTelefone());
        paciente.setResponsavelCelular(dto.getResponsavelCelular());
        paciente.setResponsavelEmail(dto.getResponsavelEmail());
        paciente.setResponsavelEstadoCivil(dto.getResponsavelEstadoCivil());
        paciente.setIndicadoPor(dto.getIndicadoPor());
        paciente.setCirurgiaoDentistaAnterior(dto.getCirurgiaoDentistaAnterior());
        paciente.setDataAtendimentoAnterior(dto.getDataAtendimentoAnterior());
        paciente.setConjugeNome(dto.getConjugeNome());
        paciente.setConjugeRg(dto.getConjugeRg());
        paciente.setConjugeCpf(dto.getConjugeCpf());
        paciente.setConjugeTelefone(dto.getConjugeTelefone());
        paciente.setConjugeCelular(dto.getConjugeCelular());
        paciente.setConjugeEmail(dto.getConjugeEmail());

        repository.save(paciente);
        return new PacienteResponseDTO(paciente);
    }

    @Transactional
    public void deletarPaciente(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Paciente não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    // 🔍 MÉTODOS DE BUSCA PERSONALIZADOS
    public List<PacienteResponseDTO> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public List<PacienteResponseDTO> buscarPorCpf(String cpf) {
        return repository.findByCpf(cpf)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public List<PacienteResponseDTO> buscarPorRg(String rg) {
        return repository.findByRg(rg)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public List<PacienteResponseDTO> buscarPorEmail(String email) {
        return repository.findByEmailContainingIgnoreCase(email)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public List<PacienteResponseDTO> buscarPorDataNascimento(String data) {
        return repository.findByDataNascimento(data)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }
}
