package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.MercadoLibreCuenta;

@Repository
public interface MercadoLibreCuentaRepository extends JpaRepository<MercadoLibreCuenta, Integer> {
}
