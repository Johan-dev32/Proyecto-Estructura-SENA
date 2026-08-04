package com.Proyecto2.Estructura_Sena.Controller;

import com.Proyecto2.Estructura_Sena.DTO.AmbienteDTO;
import com.Proyecto2.Estructura_Sena.Model.Ambiente;
import com.Proyecto2.Estructura_Sena.Service.AmbienteService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ambientes")
@CrossOrigin(origins = "*")
public class AmbienteController {

    private final AmbienteService service;

    public AmbienteController(AmbienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<AmbienteDTO> listar() {

        return service.listar()
                .stream()
                .map(this::convertirDTO)
                .toList();
    }

    @PostMapping
    public AmbienteDTO guardar(@RequestBody AmbienteDTO dto) {

        Ambiente ambiente = service.guardarDesdeDTO(dto);

        return convertirDTO(ambiente);
    }

    @PutMapping("/{id}")
    public AmbienteDTO actualizar(
            @PathVariable Long id,
            @RequestBody AmbienteDTO dto) {

        Ambiente ambiente = service.actualizarDesdeDTO(id, dto);

        return convertirDTO(ambiente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {

        service.eliminar(id);
    }

    private AmbienteDTO convertirDTO(Ambiente ambiente) {

        AmbienteDTO dto = new AmbienteDTO();

        dto.setId(ambiente.getId());

        dto.setNumero(ambiente.getNumero());

        dto.setNombre(ambiente.getNombre());

        if (ambiente.getSede() != null) {
            dto.setIdSede(ambiente.getSede().getId());
        }

        return dto;
    }
}