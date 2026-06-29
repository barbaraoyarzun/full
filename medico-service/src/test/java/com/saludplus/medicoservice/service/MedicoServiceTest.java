package com.saludplus.medicoservice.service;

import com.saludplus.medicoservice.model.Medico;
import com.saludplus.medicoservice.repository.MedicoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    @DisplayName("Debe listar todos los medicos correctamente")
    public void shouldReturnAllMedicos() {
        // Given (Arrange)
        Medico medico1 = new Medico("Juan Perez", "Cardiologia", "12345678", "juan@test.com");
        Medico medico2 = new Medico("Ana Gomez", "Pediatria", "87654321", "ana@test.com");
        when(medicoRepository.findAll()).thenReturn(Arrays.asList(medico1, medico2));

        // When (Act)
        List<Medico> result = medicoService.listarTodos();

        // Then (Assert)
        assertThat(result).hasSize(2);
        verify(medicoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debe retornar el medico cuando el ID existe")
    public void shouldReturnMedicoWhenIdExists() {
        // Given (Arrange)
        Medico medico = new Medico("Juan Perez", "Cardiologia", "12345678", "juan@test.com");
        medico.setId(1L);
        when(medicoRepository.findById(1L)).thenReturn(Optional.of(medico));

        // When (Act)
        Optional<Medico> result = medicoService.obtenerMedico(1L);

        // Then (Assert)
        assertThat(result).isPresent();
        assertThat(result.get().getNombre()).isEqualTo("Juan Perez");
        verify(medicoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Debe guardar un medico correctamente")
    public void shouldSaveMedicoCorrectly() {
        // Given (Arrange)
        Medico medico = new Medico("Juan Perez", "Cardiologia", "12345678", "juan@test.com");
        when(medicoRepository.save(medico)).thenReturn(medico);

        // When (Act)
        Medico result = medicoService.crearMedico(medico);

        // Then (Assert)
        assertThat(result).isNotNull();
        assertThat(result.getNombre()).isEqualTo("Juan Perez");
        verify(medicoRepository, times(1)).save(medico);
    }
}

