package com.consultorio.domain.user;

import com.consultorio.domain.paciente.PacienteService;
import com.consultorio.domain.prontuario_odontologico.ProntuarioOdontologicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private ProntuarioOdontologicoService prontuarioService; // Injetando o serviço de prontuários






}