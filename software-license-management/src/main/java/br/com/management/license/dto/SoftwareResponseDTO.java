package br.com.management.license.dto;

import br.com.management.license.model.Software;
import java.time.LocalDate;

public record SoftwareResponseDTO(
        Long id,
        String nome,
        String tipoLicenciamento,
        String status,
        LocalDate dataExpiracao
) {

    public SoftwareResponseDTO(Software software) {
        this(
                software.getId(),
                software.getNome(),
                software.getTipoLicenciamento(),
                software.getStatus(),
                software.getDataExpiracao()
        );
    }
}