package com.example.veterinaria.Back.service;

import com.example.veterinaria.Back.entity.Mascota;
import com.example.veterinaria.Back.repository.RepositoryVeterinaria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceVeterinaria {

    private static final Logger log = LoggerFactory.getLogger(ServiceVeterinaria.class);
    @Autowired
    private RepositoryVeterinaria repositoryVeterinaria;

    public Mascota addMascota(Mascota mascota) {
        this.repositoryVeterinaria.save(mascota);
        return mascota;
    }

    public List<Mascota> mascotaList() {
        return this.repositoryVeterinaria.findAll();

    }

    public Mascota updateMascota(long id, Mascota mascotaNueva) {
        Mascota mascota = repositoryVeterinaria.findById(idup)
                .orElseThrow(() -> new IllegalArgumentException("Mascota no encontrada"));

        mascota.setNombre(mascotaNueva.getNombre());


        return repositoryVeterinaria.save(mascota);
    }
    public void deleteMascota(Long id ){
        if (!repositoryVeterinaria.existsById(id)){
            throw new IllegalArgumentException("no encontrado por id"
            +id);
        }
         repositoryVeterinaria.deleteById(id);
        }

    }


