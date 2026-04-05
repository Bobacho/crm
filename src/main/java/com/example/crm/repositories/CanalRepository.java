package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Canal;

@Repository
public interface CanalRepository extends JpaRepository<Canal, Integer> {
}
