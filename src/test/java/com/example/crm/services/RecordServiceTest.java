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
import com.example.crm.dummy.DummyDataRecord;
import com.example.crm.repositories.RecordRepository;

@SpringBootTest
@Import(TestConfig.class)
@AutoConfigureDataJpa
public class RecordServiceTest {

	@Autowired
	private RecordService service;
	@Autowired
	private RecordRepository repository;

	@Test
	@Transactional
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		try {
			repository.save(DummyDataRecord.create());
		} catch (Exception e) {
			// Esto imprimirá la cadena completa de errores en la consola
			e.printStackTrace();

			// O mejor aún, imprime específicamente el mensaje de la causa de Hibernate
			System.out.println("DETALLE DEL ERROR: " + e.getMessage());
			throw e;
		}
		List<com.example.crm.models.Record> page = service.getAll(pageable, Optional.ofNullable(-1));
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
