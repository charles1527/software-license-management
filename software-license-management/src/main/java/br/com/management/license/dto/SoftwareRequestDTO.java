package br.com.management.license.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SoftwareRequestDTO(
        @NotBlank(message = "O nome do software é obrigatório")
        String nome,

        @NotBlank(message = "O tipo de licenciamento é obrigatório")
        String tipoLicenciamento,

        String gerenciadorLicencas,

        @NotBlank(message = "A quantidade de licenças é obrigatória")
        String quantidadeLicencas,

        String meioAcesso,

        @NotBlank(message = "A unidade é obrigatória")
        String unidade,

        String cursoResponsavel,
        LocalDate dataExpiracao,
        String coordenadorResponsavel,

        @NotBlank(message = "O status é obrigatório")
        String status,

        @NotNull(message = "Informe se o software está em uso no campus")
        Boolean emUsoNoCampus
) {
}