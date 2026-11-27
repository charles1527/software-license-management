package br.com.management.license.service;

import br.com.management.license.dto.SoftwareRequestDTO;
import br.com.management.license.dto.SoftwareResponseDTO;
import br.com.management.license.model.Software;
import br.com.management.license.repository.SoftwareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SoftwareService {

    @Autowired
    private SoftwareRepository softwareRepository;

    public SoftwareResponseDTO adicionarSoftware(SoftwareRequestDTO dados) {
        Software software = new Software();
        software.setNome(dados.nome());
        software.setTipoLicenciamento(dados.tipoLicenciamento());
        software.setGerenciadorLicencas(dados.gerenciadorLicencas());
        software.setQuantidadeLicencas(dados.quantidadeLicencas());
        software.setMeioAcesso(dados.meioAcesso());
        software.setUnidade(dados.unidade());
        software.setCursoResponsavel(dados.cursoResponsavel());
        software.setDataExpiracao(dados.dataExpiracao());
        software.setCoordenadorResponsavel(dados.coordenadorResponsavel());
        software.setStatus(dados.status());
        software.setEmUsoNoCampus(dados.emUsoNoCampus());

        Software softwareSalvo = softwareRepository.save(software);

        return new SoftwareResponseDTO(softwareSalvo);
    }

    //Get
    public Page<SoftwareResponseDTO> listarTodos(Pageable paginacao) {
        return softwareRepository.findAll(paginacao)
                .map(SoftwareResponseDTO::new);
    }

    //GetById
    public Optional<SoftwareResponseDTO> buscarPorId(Long id) {
        return softwareRepository.findById(id)
                .map(SoftwareResponseDTO::new);
    }

    //GetByStatus
    public Page<SoftwareResponseDTO> buscarPorStatus(String status, Pageable paginacao) {
        return softwareRepository.findByStatusIgnoreCase(status, paginacao)
                .map(SoftwareResponseDTO::new);
    }

    public Optional<SoftwareResponseDTO> atualizar(Long id, SoftwareRequestDTO dados) {
        Optional<Software> softwareOptional = softwareRepository.findById(id);

        if (softwareOptional.isEmpty()) {
            return Optional.empty();
        }

        Software software = softwareOptional.get();
        software.setNome(dados.nome());
        software.setTipoLicenciamento(dados.tipoLicenciamento());
        software.setGerenciadorLicencas(dados.gerenciadorLicencas());
        software.setQuantidadeLicencas(dados.quantidadeLicencas());
        software.setMeioAcesso(dados.meioAcesso());
        software.setUnidade(dados.unidade());
        software.setCursoResponsavel(dados.cursoResponsavel());
        software.setDataExpiracao(dados.dataExpiracao());
        software.setCoordenadorResponsavel(dados.coordenadorResponsavel());
        software.setStatus(dados.status());
        software.setEmUsoNoCampus(dados.emUsoNoCampus());

        Software softwareSalvo = softwareRepository.save(software);
        return Optional.of(new SoftwareResponseDTO(softwareSalvo));
    }

    public boolean deletar(Long id) {
        if (!softwareRepository.existsById(id)) {
            return false;
        }
        softwareRepository.deleteById(id);
        return true;
    }


}