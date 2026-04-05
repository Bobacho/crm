package com.example.crm.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Organizacion;
import com.example.crm.models.Usuario;

@Repository
public interface OrganizacionRepository extends JpaRepository<Organizacion, Integer> {

}
