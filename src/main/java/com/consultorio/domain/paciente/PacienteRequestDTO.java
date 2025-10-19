package com.consultorio.domain.paciente;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PacienteRequestDTO {

    @Schema(description = "Nome completo do paciente", example = "Maria Oliveira")
    @NotBlank(message = "O nome do paciente é obrigatório.")
    private String nome;

    @Schema(description = "Número do RG", example = "12.345.678-9")
    private String rg;

    @Schema(description = "Número do CPF", example = "123.456.789-00")
    @NotBlank(message = "O CPF é obrigatório.")
    @Size(min = 11, max = 14, message = "O CPF deve ter entre 11 e 14 caracteres.")
    private String cpf;

    @Schema(description = "Data de nascimento no formato dd/MM/yyyy", example = "15/05/1985")
    @NotBlank(message = "A data de nascimento é obrigatória.")
    private String dataNascimento;

    @Schema(description = "Sexo biológico do paciente", example = "Feminino")
    private String sexo;

    @Schema(description = "Cidade natal", example = "Recife")
    private String naturalidade;

    @Schema(description = "País de origem", example = "Brasileira")
    private String nacionalidade;

    @Schema(description = "Estado civil", example = "Casada")
    private String estadoCivil;

    @Schema(description = "Profissão do paciente", example = "Contadora")
    private String profissao;

    @Schema(description = "Telefone residencial", example = "(81) 3333-4444")
    private String telefone;

    @Schema(description = "Telefone celular", example = "(81) 91234-5678")
    private String celular;

    @Schema(description = "Endereço de e-mail", example = "maria.oliveira@email.com")
    @Email(message = "Informe um e-mail válido.")
    private String email;

    @Schema(description = "Endereço residencial completo", example = "Rua das Flores, 123")
    private String enderecoResidencial;

    @Schema(description = "Endereço profissional", example = "Centro Comercial Recife, sala 45")
    private String enderecoProfissional;

    @Schema(description = "Indicação de quem encaminhou o paciente", example = "Amigo")
    private String indicadoPor;

    @Schema(description = "Convênio odontológico", example = "Amil")
    private String convenio;

    @Schema(description = "Número de inscrição do convênio", example = "AML789012")
    private String numeroInscricaoConvenio;

    @Schema(description = "Nome do cirurgião-dentista anterior", example = "Dr. Pedro")
    private String cirurgiaoDentistaAnterior;

    @Schema(description = "Data do último atendimento odontológico", example = "01/09/2024")
    private String dataAtendimentoAnterior;

    @Schema(description = "Nome do responsável pelo paciente, quando aplicável", example = "Carlos Oliveira")
    private String responsavelNome;

    @Schema(description = "RG do responsável pelo paciente", example = "98.765.432-1")
    private String responsavelRg;

    @Schema(description = "CPF do responsável pelo paciente", example = "987.654.321-00")
    private String responsavelCpf;

    @Schema(description = "Telefone de contato do responsável", example = "(81) 98765-1234")
    private String responsavelTelefone;

    @Schema(description = "Celular do responsável", example = "(81) 91234-8765")
    private String responsavelCelular;

    @Schema(description = "E-mail do responsável", example = "carlos.oliveira@email.com")
    @Email(message = "Informe um e-mail válido para o responsável.")
    private String responsavelEmail;

    @Schema(description = "Estado civil do responsável", example = "Casado")
    private String responsavelEstadoCivil;

    @Schema(description = "Nome do cônjuge", example = "João Oliveira")
    private String conjugeNome;

    @Schema(description = "RG do cônjuge", example = "12.345.678-0")
    private String conjugeRg;

    @Schema(description = "CPF do cônjuge", example = "123.456.789-01")
    private String conjugeCpf;

    @Schema(description = "Telefone do cônjuge", example = "(81) 98765-4322")
    private String conjugeTelefone;

    @Schema(description = "Celular do cônjuge", example = "(81) 91234-5679")
    private String conjugeCelular;

    @Schema(description = "E-mail do cônjuge", example = "joao.oliveira@email.com")
    @Email(message = "Informe um e-mail válido para o cônjuge.")
    private String conjugeEmail;
}
