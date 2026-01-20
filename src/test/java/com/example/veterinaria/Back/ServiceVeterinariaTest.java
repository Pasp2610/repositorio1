package com.example.veterinaria.Back;

import com.example.veterinaria.Back.entity.Mascota;
import com.example.veterinaria.Back.repository.RepositoryVeterinaria;
import com.example.veterinaria.Back.service.ServiceVeterinaria;
import org.hibernate.mapping.Any;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

public class ServiceVeterinariaTest {
    @Mock
    private RepositoryVeterinaria repositoryVeterinaria;

    @InjectMocks
    private ServiceVeterinaria serviceVeterinaria;
    private Mascota mascota;

    @Test
    public void updateMascota(){
        Long id=1L;
        Mascota mascotaBD=new Mascota();
        mascotaBD.setNombre("max");
        mascotaBD.setIdMascota(id);

        Mascota mascotaNueva= new Mascota();
        mascotaNueva.setNombre("firulais");

        Mockito.when(repositoryVeterinaria.findById(id))
                .thenReturn(Optional.of(mascotaBD));
        Mockito.when(repositoryVeterinaria.save(mascotaBD)).thenReturn(mascotaBD);
    }
    @Test
    public void eliminarMascota(){
        Long id=1L;
        Mockito.when(repositoryVeterinaria.existsById(id)).thenReturn(true);
        serviceVeterinaria.deleteMascota(id);

        Mockito.verify(repositoryVeterinaria).deleteById(id);
    }
    @Test
    public void mostrarMascota(){
        List<Mascota>mascotaList= new ArrayList<>();
        Mascota mascota1= new Mascota();
        mascota1.setIdMascota(4567);
        mascota1.setNombre("max");
        mascotaList.add(mascota1);

        Mockito.when(repositoryVeterinaria.findAll()).thenReturn(mascotaList);

        List<Mascota>resultado=serviceVeterinaria.mascotaList();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(4567,resultado.get(0).getIdMascota());
        assertEquals("max",resultado.get(0).getNombre());

        Mockito.verify(repositoryVeterinaria.findAll());

    }

    @Test
    public void addMascota_debeGuardarYRetornarMascota() {

        Mascota mascota = new Mascota();
        mascota.setIdMascota(4567);
        mascota.setNombre("max");

        Mockito.when(repositoryVeterinaria.save(mascota)).thenReturn(mascota);


        Mascota resultado = serviceVeterinaria.addMascota(mascota);

        assertNotNull(resultado);
        assertEquals(4567, resultado.getIdMascota());
        assertEquals("max", resultado.getNombre());


        Mockito.verify(repositoryVeterinaria).save(mascota);
    }


}



