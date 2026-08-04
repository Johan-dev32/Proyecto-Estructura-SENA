package com.Proyecto2.Estructura_Sena.Service;

import com.Proyecto2.Estructura_Sena.DTO.AmbienteDTO;
import com.Proyecto2.Estructura_Sena.Model.Ambiente;
import com.Proyecto2.Estructura_Sena.Model.Sede;
import com.Proyecto2.Estructura_Sena.Repository.AmbienteRepository;
import com.Proyecto2.Estructura_Sena.Repository.SedeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmbienteService {

    private final AmbienteRepository repository;
    private final SedeRepository sedeRepository;

    public AmbienteService(
            AmbienteRepository repository,
            SedeRepository sedeRepository) {
        this.repository = repository;
        this.sedeRepository = sedeRepository;
    }

    public List<Ambiente> listar() {
        return repository.findAll();
    }

    public Ambiente guardarDesdeDTO(AmbienteDTO dto) {

        Ambiente ambiente = new Ambiente();

        ambiente.setNumero(dto.getNumero());
        ambiente.setNombre(dto.getNombre());

        Sede sede = sedeRepository.findById(dto.getIdSede())
                .orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        ambiente.setSede(sede);

        return repository.save(ambiente);
    }

    public Ambiente actualizarDesdeDTO(Long id, AmbienteDTO dto) {

        Ambiente ambiente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ambiente no encontrado"));

        ambiente.setNumero(dto.getNumero());
        ambiente.setNombre(dto.getNombre());

        Sede sede = sedeRepository.findById(dto.getIdSede())
                .orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        ambiente.setSede(sede);

        return repository.save(ambiente);
    }

    public void eliminar(Long id) {

        Ambiente ambiente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ambiente no encontrado"));

        repository.delete(ambiente);
    }
}