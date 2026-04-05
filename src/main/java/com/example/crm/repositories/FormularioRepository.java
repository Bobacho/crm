package com.example.crm.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Formulario;

@Repository
public interface FormularioRepository extends JpaRepository<Formulario, Integer> {
}
