package com.Proyecto2.Estructura_Sena.Controller;

import com.Proyecto2.Estructura_Sena.DTO.RegionalDTO;
import com.Proyecto2.Estructura_Sena.Model.Regional;
import com.Proyecto2.Estructura_Sena.Service.RegionalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/regionales")
public class RegionalController {

    private final RegionalService service;

    public RegionalController(RegionalService service) {
        this.service = service;
    }

    @GetMapping
    public List<RegionalDTO> listar() {
        return service.listar().stream().map(r -> {
            RegionalDTO dto = new RegionalDTO();

            dto.setId(r.getId());
            dto.setNombre(r.getNombre());
            dto.setCodigo(r.getCodigo());

            return dto;
        }).toList();
    }

    @PostMapping
    public ResponseEntity<RegionalDTO> guardar(@Valid @RequestBody RegionalDTO dto) {

        Regional regional = new Regional();
        regional.setNombre(dto.getNombre());
        regional.setCodigo(dto.getCodigo());

        Regional guardado = service.guardar(regional);

        dto.setId(guardado.getId());

        return ResponseEntity.status(201).body(dto);
    }
}