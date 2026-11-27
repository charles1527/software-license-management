package br.com.management.license.controller;

import br.com.management.license.dto.SoftwareRequestDTO;
import br.com.management.license.dto.SoftwareResponseDTO;
import br.com.management.license.service.SoftwareService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/softwares")
public class SoftwareController {

    @Autowired
    private SoftwareService softwareService;

    @GetMapping
    public ResponseEntity<Page<SoftwareResponseDTO>> listarTodos(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        Page<SoftwareResponseDTO> pagina = softwareService.listarTodos(paginacao);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoftwareResponseDTO> buscarPorId(@PathVariable Long id) {
        return softwareService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<SoftwareResponseDTO>> buscarPorStatus(
            @PathVariable String status,
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) {

        Page<SoftwareResponseDTO> pagina = softwareService.buscarPorStatus(status, paginacao);
        return ResponseEntity.ok(pagina);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SoftwareResponseDTO adicionar(@Valid @RequestBody SoftwareRequestDTO dados) {
        return softwareService.adicionarSoftware(dados);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoftwareResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody SoftwareRequestDTO dados) {

        return softwareService.atualizar(id, dados)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = softwareService.deletar(id);

        if (!deletado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}