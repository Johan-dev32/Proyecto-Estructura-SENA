package com.Proyecto2.Estructura_Sena.Controller;

import com.Proyecto2.Estructura_Sena.DTO.SedeDTO;
import com.Proyecto2.Estructura_Sena.Model.Sede;
import com.Proyecto2.Estructura_Sena.Service.SedeService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/sedes")
public class SedeController {

    private final SedeService service;

    public SedeController(SedeService service) {
        this.service = service;
    }

    @GetMapping
    public List<SedeDTO> listar() {
        return service.listar().stream().map(s -> {
            SedeDTO dto = new SedeDTO();

            dto.setId(s.getId());
            dto.setDireccion(s.getDireccion());
            dto.setTelefonoFijo(s.getTelefonoFijo());

            if (s.getCentro() != null) {
                dto.setIdCentro(s.getCentro().getId());
            }

            return dto;
        }).toList();
    }

    @PostMapping
    public ResponseEntity<SedeDTO> guardar(@Valid @RequestBody SedeDTO dto) {

        Sede sede = service.guardarDesdeDTO(dto);

        SedeDTO respuesta = new SedeDTO();
        respuesta.setId(sede.getId());
        respuesta.setDireccion(sede.getDireccion());
        respuesta.setTelefonoFijo(sede.getTelefonoFijo());

        if (sede.getCentro() != null) {
            respuesta.setIdCentro(sede.getCentro().getId());
        }

        return ResponseEntity.status(201).body(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SedeDTO> actualizar(@PathVariable Long id, @RequestBody SedeDTO dto) {

        Sede sede = service.actualizarDesdeDTO(id, dto);

        SedeDTO respuesta = new SedeDTO();
        respuesta.setId(sede.getId());
        respuesta.setDireccion(sede.getDireccion());
        respuesta.setTelefonoFijo(sede.getTelefonoFijo());

        if (sede.getCentro() != null) {
            respuesta.setIdCentro(sede.getCentro().getId());
        }

        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}