package com.example.veterinaria.Back.controller;

import com.example.veterinaria.Back.entity.Mascota;
import com.example.veterinaria.Back.repository.RepositoryVeterinaria;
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

    @PostMapping
    public ResponseEntity<Map<String, Object>> addMascota(@RequestBody Mascota mascota) {

        Map<String, Object> response = new HashMap<>();

        try {
            servicio.addMascota(mascota);
            response.put("message", "Mascota agregada con éxito");
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (Exception e) {
            response.put("message", "Error al agregar mascota");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public Iterable<Mascota> list() {
        return servicio.mascotaList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMascota(@PathVariable Long id) {
      this.servicio.deleteMascota(id);
      return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Mascota>updateMascota(@PathVariable Long id, @RequestBody Mascota mascota){
        Mascota mascotaActualizar= servicio.updateMascota(id,mascota);
        return ResponseEntity.ok(mascotaActualizar);
    }
}
