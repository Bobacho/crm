package com.example.crm.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.crm.models.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
	@Query(value = "SELECT * FROM Usuario u WHERE u.organizacion_id = :organizacionId", countQuery = "SELECT COUNT(*) FROM Usuario u WHERE u.organizacion_id = :organizacionId", nativeQuery = true)
	Page<Usuario> findByOrganizacionId(Pageable page, Integer organizacionId);

	Optional<Usuario> findByNombreUsuario(String nombreUsuario);
}
