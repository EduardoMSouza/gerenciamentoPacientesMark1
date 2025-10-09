package com.consultorio.domain.ficha_medica;

import com.consultorio.domain.paciente.Paciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class FichaMedicaService {

    @Autowired
    private FichaMedicaRepository repository;

    /**
     * Salva uma nova ficha médica associada a um paciente.
     * @param fichaMedica A ficha médica a ser salva
     * @return A ficha médica salva
     * @throws IllegalArgumentException se os dados obrigatórios estiverem ausentes ou inválidos
     */
    public FichaMedica salvar(FichaMedica fichaMedica) {
        // Validações básicas
        if (fichaMedica == null) {
            throw new IllegalArgumentException("A ficha médica não pode ser nula.");
        }

        Paciente paciente = fichaMedica.getPaciente();
        if (paciente == null || paciente.getId() == null) {
            throw new IllegalArgumentException("O paciente associado à ficha médica é inválido.");
        }

        // Validação de campos obrigatórios
        if (fichaMedica.getQueixaPrincipal() == null || fichaMedica.getQueixaPrincipal().trim().isEmpty()) {
            throw new IllegalArgumentException("A queixa principal é obrigatória.");
        }

        // Adiciona data de criação, se não estiver preenchida
        if (fichaMedica.getDataCriacao() == null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            fichaMedica.setDataCriacao(LocalDateTime.now().format(formatter)); // 06/10/2025 14:40:00
        }

        // Validações adicionais (ex.: consistência de dados)
        if (fichaMedica.isGestante() && (fichaMedica.getSemanasGestacao() == null || fichaMedica.getSemanasGestacao() <= 0)) {
            throw new IllegalArgumentException("Semanas de gestação devem ser informadas para pacientes gestantes.");
        }

        return repository.save(fichaMedica);
    }

    /**
     * Busca uma ficha médica pelo ID.
     * @param id O ID da ficha médica
     * @return A ficha médica encontrada
     * @throws RuntimeException se a ficha médica não for encontrada
     */
    public FichaMedica buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ficha médica não encontrada com ID: " + id));
    }

    /**
     * Busca todas as fichas médicas de um paciente pelo ID do paciente.
     * @param pacienteId O ID do paciente
     * @return Lista de fichas médicas
     * @throws RuntimeException se o paciente não tiver fichas
     */
    public List<FichaMedica> buscarPorPacienteId(Long pacienteId) {
        List<FichaMedica> fichas = repository.findByPacienteId(pacienteId);
        if (fichas.isEmpty()) {
            throw new RuntimeException("Nenhuma ficha médica encontrada para o paciente com ID: " + pacienteId);
        }
        return fichas;
    }
}