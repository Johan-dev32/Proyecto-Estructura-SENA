package com.Proyecto2.Estructura_Sena.Service;

import com.Proyecto2.Estructura_Sena.DTO.CentroDTO;
import com.Proyecto2.Estructura_Sena.Model.Centro;
import com.Proyecto2.Estructura_Sena.Model.Regional;
import com.Proyecto2.Estructura_Sena.Repository.CentroRepository;
import com.Proyecto2.Estructura_Sena.Repository.RegionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentroService {

    private final CentroRepository repository;
    private final RegionalRepository regionalRepository;

    public CentroService(CentroRepository repository, RegionalRepository regionalRepository) {
        this.repository = repository;
        this.regionalRepository = regionalRepository;
    }

    public List<Centro> listar() {
        return repository.findAll();
    }

    public Centro guardarDesdeDTO(CentroDTO dto) {

        Centro centro = new Centro();
        centro.setNombre(dto.getNombre());
        centro.setCodigo(dto.getCodigo());

        if (dto.getIdRegional() != null) {
            Regional regional = regionalRepository.findById(dto.getIdRegional())
                    .orElseThrow(() -> new RuntimeException("Regional no encontrada"));

            centro.setRegional(regional);
        }

        return repository.save(centro);
    }

    public Centro actualizarDesdeDTO(Long id, CentroDTO dto) {

        Centro centro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Centro no encontrado"));

        centro.setNombre(dto.getNombre());
        centro.setCodigo(dto.getCodigo());

        if (dto.getIdRegional() != null) {
            Regional regional = regionalRepository.findById(dto.getIdRegional())
                    .orElseThrow(() -> new RuntimeException("Regional no encontrada"));

            centro.setRegional(regional);
        }

        return repository.save(centro);
    }

    public void eliminar(Long id) {

        Centro centro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Centro no encontrado"));

        repository.delete(centro);
    }
}