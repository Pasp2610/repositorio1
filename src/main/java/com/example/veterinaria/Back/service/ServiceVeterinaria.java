package com.example.veterinaria.Back.service;

import com.example.veterinaria.Back.entity.Mascota;
import com.example.veterinaria.Back.repository.RepositoryVeterinaria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceVeterinaria  {

    @Autowired
private  RepositoryVeterinaria repositoryVeterinaria;

    public Mascota addMascota(Mascota mascota){
        this.repositoryVeterinaria.save(mascota);
        return mascota;
    }
    public List<Mascota>mascotaList(){
        return this.repositoryVeterinaria.findAll();

    }
}
