package com.example.crm.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Metadatos;

@Repository
public interface MetadatosRepository extends JpaRepository<Metadatos, Integer> {

  @Query(value = "SELECT * FROM Metadatos m WHERE m.organizacion_id = :organizacionId", countQuery = "SELECT COUNT(*) FROM Metadatos m WHERE m.organizacion_id = :organizacionId", nativeQuery = true)
  public Page<Metadatos> findByOrganizacionId(Pageable page, Integer organizacionId);
}
