package com.example.veterinaria.Back.controller;

import com.example.veterinaria.Back.entity.Mascota;
import com.example.veterinaria.Back.service.ServiceVeterinaria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/mascota/api")

public class ControllerVeterinaria {
    @Autowired
    private ServiceVeterinaria servicio;
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Map<String,Object>> addMascota(@RequestBody Mascota mascota){
       Map<String ,Object>response = new HashMap<>();
        try {
            this.servicio.addMascota(mascota);
            response.put("message","mascota agregada con exito");
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }catch (Exception e){
            response.put("message", "error al agregar mascota ");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);

        }


    }
    @GetMapping
    Iterable<Mascota>List (){
        return this.servicio.mascotaList();
    }
}
