package com.example.crm.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.AutoConfigureDataJpa;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import com.example.crm.TestConfig;
import com.example.crm.repositories.UsuarioRepository;
import com.example.crm.dummy.DummyDataUsuario;
import com.example.crm.models.Usuario;

@SpringBootTest
@Import(TestConfig.class)
@AutoConfigureDataJpa
public class UsuarioServiceTest {

	@Autowired
	private UsuarioService service;
	@Autowired
	private UsuarioRepository repository;

	@Test
	@Transactional
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		for (int i = 0; i < 15; i++) {
			repository.save(DummyDataUsuario.create());
		}
		List<Usuario> page = service.getAll(pageable, Optional.ofNullable(-1));
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
