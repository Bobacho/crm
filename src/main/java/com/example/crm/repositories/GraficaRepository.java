package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Grafica;

@Repository
public interface GraficaRepository extends JpaRepository<Grafica, Integer> {
}
