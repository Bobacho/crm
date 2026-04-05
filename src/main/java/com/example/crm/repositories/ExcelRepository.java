package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Excel;

@Repository
public interface ExcelRepository extends JpaRepository<Excel, Integer> {
}
