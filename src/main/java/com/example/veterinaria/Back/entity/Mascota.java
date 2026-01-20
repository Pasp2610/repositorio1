package com.example.veterinaria.Back.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mascotas")

public class Mascota {

    @Id

    private  long idMascota;
    @Column( nullable = false,length = 10)
    private String nombre;

    public Mascota() {
    }

    public Mascota(long idMascota, String nombre) {
        this.idMascota = idMascota;
        this.nombre = nombre;
    }

    public long getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(long idMascota) {
        this.idMascota = idMascota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
