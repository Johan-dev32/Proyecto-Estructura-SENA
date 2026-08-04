package com.Proyecto2.Estructura_Sena.Service;

import com.Proyecto2.Estructura_Sena.DTO.SedeDTO;
import com.Proyecto2.Estructura_Sena.Model.Sede;
import com.Proyecto2.Estructura_Sena.Model.Centro;
import com.Proyecto2.Estructura_Sena.Repository.SedeRepository;
import com.Proyecto2.Estructura_Sena.Repository.CentroRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SedeService {

    private final SedeRepository repository;
    private final CentroRepository centroRepository;

    public SedeService(SedeRepository repository, CentroRepository centroRepository) {
        this.repository = repository;
        this.centroRepository = centroRepository;
    }

    // LISTAR
    public List<Sede> listar() {
        return repository.findAll();
    }

    // GUARDAR DESDE DTO
    public Sede guardarDesdeDTO(SedeDTO dto) {

        Sede sede = new Sede();
        sede.setDireccion(dto.getDireccion());
        sede.setTelefonoFijo(dto.getTelefonoFijo());

        if (dto.getIdCentro() != null) {
            Centro centro = centroRepository.findById(dto.getIdCentro())
                    .orElseThrow(() -> new RuntimeException("Centro no encontrado"));

            sede.setCentro(centro);
        }

        return repository.save(sede);
    }

    // ACTUALIZAR DESDE DTO
    public Sede actualizarDesdeDTO(Long id, SedeDTO dto) {

        Sede sede = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        sede.setDireccion(dto.getDireccion());
        sede.setTelefonoFijo(dto.getTelefonoFijo());

        if (dto.getIdCentro() != null) {
            Centro centro = centroRepository.findById(dto.getIdCentro())
                    .orElseThrow(() -> new RuntimeException("Centro no encontrado"));

            sede.setCentro(centro);
        }

        return repository.save(sede);
    }

    // ELIMINAR
    public void eliminar(Long id) {

        Sede sede = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sede no encontrada"));

        repository.delete(sede);
    }
}