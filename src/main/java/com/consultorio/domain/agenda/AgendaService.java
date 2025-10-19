package com.consultorio.domain.agenda;

import com.consultorio.domain.paciente.Paciente;
import com.consultorio.domain.paciente.PacienteRepository;
import com.consultorio.domain.profissional.Profissional;
import com.consultorio.domain.profissional.ProfissionalRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AgendaService {

    private final AgendaRepository agendaRepository;
    private final ProfissionalRepository profissionalRepository;
    private final PacienteRepository pacienteRepository;
    private final ConsultaRepository consultaRepository;

    @Transactional
    public AgendaResponseDTO criarAgenda(AgendaRequestDTO request) {
        Profissional profissional = profissionalRepository.findById(request.getProfissionalId())
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado."));

        if (agendaRepository.existsByProfissionalId(profissional.getId())) {
            throw new IllegalArgumentException("O profissional informado já possui uma agenda cadastrada.");
        }

        Agenda agenda = new Agenda();
        agenda.setProfissional(profissional);
        Agenda saved = agendaRepository.save(agenda);
        return montarAgendaResponse(saved);
    }

    @Transactional
    public AgendaResponseDTO criarAgendaSeNaoExistir(Long profissionalId) {
        return agendaRepository.findByProfissionalId(profissionalId)
                .map(this::montarAgendaResponse)
                .orElseGet(() -> {
                    AgendaRequestDTO request = new AgendaRequestDTO();
                    request.setProfissionalId(profissionalId);
                    return criarAgenda(request);
                });
    }

    @Transactional(readOnly = true)
    public List<AgendaResponseDTO> listarAgendas() {
        return agendaRepository.findAll().stream()
                .map(this::montarAgendaResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AgendaResponseDTO buscarAgendaPorProfissional(Long profissionalId) {
        Agenda agenda = agendaRepository.findByProfissionalId(profissionalId)
                .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada para o profissional informado."));
        return montarAgendaResponse(agenda);
    }

    @Transactional
    public ConsultaResponseDTO agendarConsulta(Long profissionalId, ConsultaRequestDTO request) {
        Agenda agenda = agendaRepository.findByProfissionalId(profissionalId)
                .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada para o profissional informado."));

        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado."));

        validarHorario(request.inicio(), request.fim());
        validarConflitoHorarioNovo(agenda.getId(), request.inicio(), request.fim());

        Consulta consulta = new Consulta();
        consulta.setAgenda(agenda);
        consulta.setPaciente(paciente);
        consulta.setInicio(request.inicio());
        consulta.setFim(request.fim());
        consulta.setObservacoes(request.observacoes());
        consulta.setResponsavelAgendamento(request.responsavelAgendamento());
        consulta.setStatus(StatusConsulta.AGENDADA);

        Consulta salva = consultaRepository.save(consulta);
        return new ConsultaResponseDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> listarConsultas(Long profissionalId) {
        Agenda agenda = agendaRepository.findByProfissionalId(profissionalId)
                .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada para o profissional informado."));

        return consultaRepository.findByAgendaIdOrderByInicioAsc(agenda.getId()).stream()
                .map(ConsultaResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public ConsultaResponseDTO atualizarConsulta(Long profissionalId, Long consultaId, ConsultaAtualizacaoRequestDTO request) {
        Consulta consulta = consultaRepository.findByIdAndAgendaProfissionalId(consultaId, profissionalId)
                .orElseThrow(() -> new IllegalArgumentException("Consulta não encontrada para o profissional informado."));

        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado."));

        validarHorario(request.inicio(), request.fim());
        validarConflitoHorarioExistente(consulta.getAgenda().getId(), consulta.getId(), request.inicio(), request.fim());

        consulta.setPaciente(paciente);
        consulta.setInicio(request.inicio());
        consulta.setFim(request.fim());
        consulta.setObservacoes(request.observacoes());

        Consulta salva = consultaRepository.save(consulta);
        return new ConsultaResponseDTO(salva);
    }

    @Transactional
    public ConsultaResponseDTO atualizarStatusConsulta(Long profissionalId, Long consultaId, AtualizarStatusConsultaRequestDTO request) {
        Consulta consulta = consultaRepository.findByIdAndAgendaProfissionalId(consultaId, profissionalId)
                .orElseThrow(() -> new IllegalArgumentException("Consulta não encontrada para o profissional informado."));

        consulta.setStatus(request.status());
        Consulta salva = consultaRepository.save(consulta);
        return new ConsultaResponseDTO(salva);
    }

    private void validarHorario(LocalDateTime inicio, LocalDateTime fim) {
        if (inicio == null || fim == null) {
            throw new IllegalArgumentException("Os horários de início e fim devem ser informados.");
        }

        if (!fim.isAfter(inicio)) {
            throw new IllegalArgumentException("O horário de término deve ser posterior ao horário de início.");
        }
    }

    private void validarConflitoHorarioNovo(Long agendaId, LocalDateTime inicio, LocalDateTime fim) {
        boolean existeConflito = consultaRepository.existsByAgendaIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
                agendaId,
                StatusConsulta.CANCELADA,
                fim,
                inicio
        );

        if (existeConflito) {
            throw new IllegalArgumentException("Já existe uma consulta agendada para o período informado.");
        }
    }

    private void validarConflitoHorarioExistente(Long agendaId, Long consultaId, LocalDateTime inicio, LocalDateTime fim) {
        boolean existeConflito = consultaRepository.existsByAgendaIdAndStatusNotAndIdNotAndInicioLessThanAndFimGreaterThan(
                agendaId,
                StatusConsulta.CANCELADA,
                consultaId,
                fim,
                inicio
        );

        if (existeConflito) {
            throw new IllegalArgumentException("Já existe uma consulta agendada para o período informado.");
        }
    }

    private AgendaResponseDTO montarAgendaResponse(Agenda agenda) {
        List<ConsultaResponseDTO> consultas = consultaRepository.findByAgendaIdOrderByInicioAsc(agenda.getId()).stream()
                .map(ConsultaResponseDTO::new)
                .collect(Collectors.toList());
        return new AgendaResponseDTO(agenda, consultas);
    }
}
