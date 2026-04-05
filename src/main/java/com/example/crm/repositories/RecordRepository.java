package com.example.crm.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordRepository extends JpaRepository<com.example.crm.models.Record, Integer> {
  @Query(value = "SELECT * FROM Record r WHERE r.metadatos_id = :metadatosId", nativeQuery = true, countQuery = "SELECT COUNT(*) FROM Record r WHERE r.metadatos_id = :metadatosId")
  public Page<com.example.crm.models.Record> findByMetadatosId(Pageable page, Integer metadatosId);
}
