package com.Proyecto2.Estructura_Sena;

import com.Proyecto2.Estructura_Sena.DTO.SedeDTO;
import com.Proyecto2.Estructura_Sena.Model.Centro;
import com.Proyecto2.Estructura_Sena.Model.Sede;
import com.Proyecto2.Estructura_Sena.Repository.CentroRepository;
import com.Proyecto2.Estructura_Sena.Repository.SedeRepository;
import com.Proyecto2.Estructura_Sena.Service.SedeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SedeServiceTest {

    @Mock
    private SedeRepository sedeRepository;

    @Mock
    private CentroRepository centroRepository;

    @InjectMocks
    private SedeService sedeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarSedes() {

        Sede sede = new Sede();
        sede.setId(1L);

        when(sedeRepository.findAll()).thenReturn(Arrays.asList(sede));

        assertEquals(1, sedeService.listar().size());

        verify(sedeRepository).findAll();
    }

    @Test
    void guardarSede() {

        Centro centro = new Centro();
        centro.setId(1L);

        SedeDTO dto = new SedeDTO();
        dto.setDireccion("Calle 100");
        dto.setTelefonoFijo("6011234567");
        dto.setIdCentro(1L);

        when(centroRepository.findById(1L)).thenReturn(Optional.of(centro));

        when(sedeRepository.save(any(Sede.class)))
                .thenAnswer(i -> i.getArgument(0));

        Sede resultado = sedeService.guardarDesdeDTO(dto);

        assertEquals("Calle 100", resultado.getDireccion());

        verify(sedeRepository).save(any(Sede.class));
    }

    @Test
    void actualizarSede() {

        Centro centro = new Centro();
        centro.setId(1L);

        Sede sede = new Sede();
        sede.setId(1L);

        SedeDTO dto = new SedeDTO();
        dto.setDireccion("Nueva Dirección");
        dto.setTelefonoFijo("6019999999");
        dto.setIdCentro(1L);

        when(sedeRepository.findById(1L)).thenReturn(Optional.of(sede));
        when(centroRepository.findById(1L)).thenReturn(Optional.of(centro));

        when(sedeRepository.save(any(Sede.class)))
                .thenAnswer(i -> i.getArgument(0));

        Sede resultado = sedeService.actualizarDesdeDTO(1L, dto);

        assertEquals("Nueva Dirección", resultado.getDireccion());

        verify(sedeRepository).save(any(Sede.class));
    }

    @Test
    void eliminarSede() {

        Sede sede = new Sede();
        sede.setId(1L);

        when(sedeRepository.findById(1L)).thenReturn(Optional.of(sede));

        sedeService.eliminar(1L);

        verify(sedeRepository).delete(sede);
    }

}