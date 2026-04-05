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
import com.example.crm.dummy.DummyDataCanal;
import com.example.crm.models.Canal;
import com.example.crm.repositories.CanalRepository;

@SpringBootTest
@Import(TestConfig.class)
public class CanalServiceTest {

	@Autowired
	private CanalService service;
	@Autowired
	private CanalRepository repository;

	@Test
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		for (int i = 0; i < 15; i++) {
			repository.save(DummyDataCanal.create());
		}
		List<Canal> page = service.getAll();
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
