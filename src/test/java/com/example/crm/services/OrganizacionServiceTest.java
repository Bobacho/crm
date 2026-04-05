package com.example.crm.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import com.example.crm.TestConfig;
import com.example.crm.dummy.DummyDataOrganizacion;
import com.example.crm.models.Organizacion;
import com.example.crm.repositories.OrganizacionRepository;

@SpringBootTest
@Import(TestConfig.class)
public class OrganizacionServiceTest {

	@Autowired
	private OrganizacionService service;
	@Autowired
	private OrganizacionRepository repository;

	@Test
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		for (int i = 0; i < 15; i++) {
			repository.save(DummyDataOrganizacion.create());
		}
		List<Organizacion> page = service.getAll(pageable).toList();
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
