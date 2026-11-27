package br.com.management.license.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@Entity
@Table(name = "tb_software")
public class Software {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(name = "tipo_licenciamento", length = 50)
    private String tipoLicenciamento;

    @Column(name = "gerenciador_licencas", length = 100)
    private String gerenciadorLicencas;

    @Column(name = "qtd_licencas", length = 20)
    private String quantidadeLicencas;

    @Column(name = "meio_acesso", length = 50)
    private String meioAcesso;

    @Column(length = 50)
    private String unidade;

    @Column(name = "curso_responsavel", length = 100)
    private String cursoResponsavel;

    @Column(name = "data_expiracao")
    private LocalDate dataExpiracao;

    @Column(name = "coordenador_responsavel", length = 100)
    private String coordenadorResponsavel;

    @Column(length = 20)
    private String status;

    @Column(name = "em_uso_no_campus")
    private Boolean emUsoNoCampus;
}