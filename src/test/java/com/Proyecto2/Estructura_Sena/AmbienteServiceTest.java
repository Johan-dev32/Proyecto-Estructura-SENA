package com.Proyecto2.Estructura_Sena;

import com.Proyecto2.Estructura_Sena.DTO.AmbienteDTO;
import com.Proyecto2.Estructura_Sena.Model.Ambiente;
import com.Proyecto2.Estructura_Sena.Model.Sede;
import com.Proyecto2.Estructura_Sena.Repository.AmbienteRepository;
import com.Proyecto2.Estructura_Sena.Repository.SedeRepository;
import com.Proyecto2.Estructura_Sena.Service.AmbienteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AmbienteServiceTest {

    @Mock
    private AmbienteRepository ambienteRepository;

    @Mock
    private SedeRepository sedeRepository;

    @InjectMocks
    private AmbienteService ambienteService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarAmbientes() {

        Ambiente ambiente = new Ambiente();
        ambiente.setId(1L);

        when(ambienteRepository.findAll()).thenReturn(Arrays.asList(ambiente));

        assertEquals(1, ambienteService.listar().size());

        verify(ambienteRepository).findAll();
    }

    @Test
    void guardarAmbiente() {

        Sede sede = new Sede();
        sede.setId(1L);

        AmbienteDTO dto = new AmbienteDTO();
        dto.setNumero("201");
        dto.setNombre("Laboratorio");
        dto.setIdSede(1L);

        when(sedeRepository.findById(1L)).thenReturn(Optional.of(sede));

        when(ambienteRepository.save(any(Ambiente.class)))
                .thenAnswer(i -> i.getArgument(0));

        Ambiente resultado = ambienteService.guardarDesdeDTO(dto);

        assertEquals("Laboratorio", resultado.getNombre());

        verify(ambienteRepository).save(any(Ambiente.class));
    }

    @Test
    void actualizarAmbiente() {

        Sede sede = new Sede();
        sede.setId(1L);

        Ambiente ambiente = new Ambiente();
        ambiente.setId(1L);

        AmbienteDTO dto = new AmbienteDTO();
        dto.setNumero("301");
        dto.setNombre("Sala de Sistemas");
        dto.setIdSede(1L);

        when(ambienteRepository.findById(1L)).thenReturn(Optional.of(ambiente));
        when(sedeRepository.findById(1L)).thenReturn(Optional.of(sede));

        when(ambienteRepository.save(any(Ambiente.class)))
                .thenAnswer(i -> i.getArgument(0));

        Ambiente resultado = ambienteService.actualizarDesdeDTO(1L, dto);

        assertEquals("Sala de Sistemas", resultado.getNombre());

        verify(ambienteRepository).save(any(Ambiente.class));
    }

    @Test
    void eliminarAmbiente() {

        Ambiente ambiente = new Ambiente();
        ambiente.setId(1L);

        when(ambienteRepository.findById(1L)).thenReturn(Optional.of(ambiente));

        ambienteService.eliminar(1L);

        verify(ambienteRepository).delete(ambiente);
    }

}