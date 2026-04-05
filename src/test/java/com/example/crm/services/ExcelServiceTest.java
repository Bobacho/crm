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
import com.example.crm.dummy.DummyDataExcel;
import com.example.crm.models.Excel;
import com.example.crm.repositories.ExcelRepository;

@SpringBootTest
@Import(TestConfig.class)
public class ExcelServiceTest {

	@Autowired
	private ExcelService service;
	@Autowired
	private ExcelRepository repository;

	@Test
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		for (int i = 0; i < 15; i++) {
			repository.save(DummyDataExcel.create());
		}
		List<Excel> page = service.getAll();
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
