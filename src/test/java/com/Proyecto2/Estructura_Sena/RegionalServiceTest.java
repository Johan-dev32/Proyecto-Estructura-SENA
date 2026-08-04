package com.Proyecto2.Estructura_Sena;

import com.Proyecto2.Estructura_Sena.Model.Regional;
import com.Proyecto2.Estructura_Sena.Repository.RegionalRepository;
import com.Proyecto2.Estructura_Sena.Service.RegionalService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegionalServiceTest {

    @Mock
    private RegionalRepository regionalRepository;

    @InjectMocks
    private RegionalService regionalService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deberiaListarRegionales() {

        Regional regional = new Regional();
        regional.setId(1L);
        regional.setNombre("Regional Bogotá");
        regional.setCodigo("REG001");

        when(regionalRepository.findAll())
                .thenReturn(Arrays.asList(regional));

        List<Regional> resultado = regionalService.listar();

        assertEquals(1, resultado.size());
        assertEquals("Regional Bogotá", resultado.get(0).getNombre());

        verify(regionalRepository).findAll();
    }

    @Test
    void deberiaGuardarRegional() {

        Regional regional = new Regional();
        regional.setNombre("Regional Antioquia");
        regional.setCodigo("REG002");

        when(regionalRepository.save(regional))
                .thenReturn(regional);

        Regional resultado = regionalService.guardar(regional);

        assertNotNull(resultado);
        assertEquals("Regional Antioquia", resultado.getNombre());

        verify(regionalRepository).save(regional);
    }

    @Test
    void deberiaObtenerRegionalPorId() {

        Regional regional = new Regional();
        regional.setId(1L);
        regional.setNombre("Regional Bogotá");

        when(regionalRepository.findById(1L))
                .thenReturn(Optional.of(regional));

        Regional resultado = regionalService.obtener(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());

        verify(regionalRepository).findById(1L);
    }

    @Test
    void deberiaEliminarRegional() {

        doNothing().when(regionalRepository).deleteById(1L);

        regionalService.eliminar(1L);

        verify(regionalRepository).deleteById(1L);
    }

}