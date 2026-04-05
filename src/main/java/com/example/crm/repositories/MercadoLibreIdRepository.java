package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.MercadoLibreId;

@Repository
public interface MercadoLibreIdRepository extends JpaRepository<MercadoLibreId, Integer> {
}
