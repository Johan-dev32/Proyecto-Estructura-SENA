package com.Proyecto2.Estructura_Sena.Service;

import com.Proyecto2.Estructura_Sena.Model.Regional;
import com.Proyecto2.Estructura_Sena.Repository.RegionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionalService {

    private final RegionalRepository repo;

    public RegionalService(RegionalRepository repo) {
        this.repo = repo;
    }

    public List<Regional> listar() {
        return repo.findAll();
    }

    public Regional guardar(Regional regional) {
        return repo.save(regional);
    }

    public Regional obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
