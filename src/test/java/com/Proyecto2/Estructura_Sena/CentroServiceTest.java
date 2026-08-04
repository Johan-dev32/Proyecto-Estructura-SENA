package com.Proyecto2.Estructura_Sena;

import com.Proyecto2.Estructura_Sena.DTO.CentroDTO;
import com.Proyecto2.Estructura_Sena.Model.Centro;
import com.Proyecto2.Estructura_Sena.Model.Regional;
import com.Proyecto2.Estructura_Sena.Repository.CentroRepository;
import com.Proyecto2.Estructura_Sena.Repository.RegionalRepository;
import com.Proyecto2.Estructura_Sena.Service.CentroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CentroServiceTest {

    @Mock
    private CentroRepository centroRepository;

    @Mock
    private RegionalRepository regionalRepository;

    @InjectMocks
    private CentroService centroService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarCentros() {

        Centro centro = new Centro();
        centro.setId(1L);
        centro.setNombre("Centro de Gestión");

        when(centroRepository.findAll()).thenReturn(Arrays.asList(centro));

        assertEquals(1, centroService.listar().size());

        verify(centroRepository).findAll();
    }

    @Test
    void guardarCentroDesdeDTO() {

        Regional regional = new Regional();
        regional.setId(1L);

        CentroDTO dto = new CentroDTO();
        dto.setNombre("Centro TIC");
        dto.setCodigo("CGMLTI");
        dto.setIdRegional(1L);

        when(regionalRepository.findById(1L)).thenReturn(Optional.of(regional));

        when(centroRepository.save(any(Centro.class)))
                .thenAnswer(i -> i.getArgument(0));

        Centro resultado = centroService.guardarDesdeDTO(dto);

        assertEquals("Centro TIC", resultado.getNombre());
        assertEquals("CGMLTI", resultado.getCodigo());

        verify(centroRepository).save(any(Centro.class));
    }

    @Test
    void actualizarCentro() {

        Regional regional = new Regional();
        regional.setId(1L);

        Centro centro = new Centro();
        centro.setId(1L);

        CentroDTO dto = new CentroDTO();
        dto.setNombre("Centro Actualizado");
        dto.setCodigo("001");
        dto.setIdRegional(1L);

        when(centroRepository.findById(1L)).thenReturn(Optional.of(centro));
        when(regionalRepository.findById(1L)).thenReturn(Optional.of(regional));
        when(centroRepository.save(any(Centro.class)))
                .thenAnswer(i -> i.getArgument(0));

        Centro resultado = centroService.actualizarDesdeDTO(1L, dto);

        assertEquals("Centro Actualizado", resultado.getNombre());

        verify(centroRepository).save(any(Centro.class));
    }

    @Test
    void eliminarCentro() {

        Centro centro = new Centro();
        centro.setId(1L);

        when(centroRepository.findById(1L)).thenReturn(Optional.of(centro));

        centroService.eliminar(1L);

        verify(centroRepository).delete(centro);
    }

}