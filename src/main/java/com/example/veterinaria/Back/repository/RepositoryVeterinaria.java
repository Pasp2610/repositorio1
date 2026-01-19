package com.example.veterinaria.Back.repository;

import com.example.veterinaria.Back.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryVeterinaria  extends JpaRepository<Mascota ,Long> {

}
