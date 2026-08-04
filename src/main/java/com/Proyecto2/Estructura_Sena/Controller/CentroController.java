package com.Proyecto2.Estructura_Sena.Controller;

import com.Proyecto2.Estructura_Sena.DTO.CentroDTO;
import com.Proyecto2.Estructura_Sena.Model.Centro;
import com.Proyecto2.Estructura_Sena.Service.CentroService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/centros")
public class CentroController {

    private final CentroService service;

    public CentroController(CentroService service) {
        this.service = service;
    }

    @GetMapping
    public List<CentroDTO> listar() {

        return service.listar().stream().map(c -> {
            CentroDTO dto = new CentroDTO();

            dto.setId(c.getId());
            dto.setNombre(c.getNombre());
            dto.setCodigo(c.getCodigo());

            if (c.getRegional() != null) {
                dto.setIdRegional(c.getRegional().getId());
            }

            return dto;
        }).toList();
    }

    @PostMapping
    public ResponseEntity<CentroDTO> guardar(@Valid @RequestBody CentroDTO dto) {

        Centro centro = service.guardarDesdeDTO(dto);

        dto.setId(centro.getId());

        return ResponseEntity.status(201).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CentroDTO> actualizar(@PathVariable Long id, @RequestBody CentroDTO dto) {

        Centro actualizado = service.actualizarDesdeDTO(id, dto);

        CentroDTO response = new CentroDTO();
        response.setId(actualizado.getId());
        response.setNombre(actualizado.getNombre());
        response.setCodigo(actualizado.getCodigo());

        if (actualizado.getRegional() != null) {
            response.setIdRegional(actualizado.getRegional().getId());
        }

        return ResponseEntity.ok(response);
    }
}
