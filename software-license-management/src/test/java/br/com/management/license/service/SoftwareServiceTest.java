package br.com.management.license.service;

import br.com.management.license.dto.SoftwareRequestDTO;
import br.com.management.license.dto.SoftwareResponseDTO;
import br.com.management.license.model.Software;
import br.com.management.license.repository.SoftwareRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SoftwareServiceTest  {

    @Mock
    private SoftwareRepository softwareRepository;

    @InjectMocks
    private SoftwareService softwareService;

    @Test
    void deveDeletarSoftwareExistente(){
        Long id = 1L;
        when(softwareRepository.existsById(id)).thenReturn(true);
        boolean resultado = softwareService.deletar(id);
        assertTrue(resultado);
        verify(softwareRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("Deve retornar false ao tentar deletar um software inexistente")
    void naoDeveDeletarSoftwareInexistente() {
        Long id = 99L;
        when(softwareRepository.existsById(id)).thenReturn(false);
        boolean resultado = softwareService.deletar(id);
        assertFalse(resultado);
        verify(softwareRepository, never()).deleteById(id);
    }

    @Test
    @DisplayName("Deve salvar um software e retornar o DTO corretamente")
    void deveAdicionarSoftwareComSucesso() {
        SoftwareRequestDTO request = new SoftwareRequestDTO(
          "IntelliJ", "Assinatura", "Online", "50", "Login",
                "Campus Central", "ADS", LocalDate.of(2027, 12, 31), "Carlos Silva", "Ativo", true
        );

        Software softwareSalvo = new Software();
        softwareSalvo.setId(1L);
        softwareSalvo.setNome("IntelliJ IDEA");
        softwareSalvo.setTipoLicenciamento("Assinatura");
        softwareSalvo.setStatus("Ativo");
        softwareSalvo.setDataExpiracao(LocalDate.of(2027, 12, 31));

        when(softwareRepository.save(any(Software.class))).thenReturn(softwareSalvo);

        SoftwareResponseDTO response = softwareService.adicionarSoftware(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("IntelliJ IDEA", response.nome());
        assertEquals("Ativo", response.status());
        verify(softwareRepository, times(1)).save(any(Software.class));

    }


}

