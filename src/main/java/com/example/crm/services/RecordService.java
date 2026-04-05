package com.example.crm.services;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.JsonNode;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import java.util.Optional;

import com.example.crm.repositories.*;
import com.example.crm.dto.RecordDto;

@Service
@RequiredArgsConstructor
public class RecordService {
	private final RecordRepository repository;
	private final TransactionTemplate transactionTemplate;
	private final Executor dbExecutor;
	private AtomicInteger size = new AtomicInteger(0);

	public List<com.example.crm.models.Record> getAll(Pageable page, Optional<Integer> metadatosId) {
		if (!metadatosId.isPresent()) {
			return repository.findAll(page).toList();
		}
		return repository.findByMetadatosId(page, metadatosId.get()).toList();
	}

	public int getSize() {
		return size.get();
	}

	public Optional<com.example.crm.models.Record> getById(Integer id) {
		return repository.findById(id);
	}

	public CompletableFuture<com.example.crm.models.Record> saveAsync(com.example.crm.models.Record item) {
		return CompletableFuture.supplyAsync(() -> transactionTemplate.execute(status -> {
			try {
				size.incrementAndGet();
				return repository.save(item);
			} catch (Exception e) {
				status.setRollbackOnly();
				size.decrementAndGet();
				throw e;
			}
		}), dbExecutor);
	}

	public CompletableFuture<Void> deleteAsync(Integer id) {
		return CompletableFuture.runAsync(() -> transactionTemplate.executeWithoutResult(status -> {
			try {
				size.decrementAndGet();
				repository.deleteById(id);
			} catch (Exception e) {
				status.setRollbackOnly();
				size.incrementAndGet();
				throw e;
			}
		}), dbExecutor);
	}

	public CompletableFuture<Integer> add(com.example.crm.models.Record item) {
		return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);
	}

	public CompletableFuture<Integer> editById(Integer id, RecordDto dto) {
		return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
				.thenCompose(r -> {
					if (r.isPresent()) {
						return saveAsync(new com.example.crm.models.Record(dto, id)).thenApply(res -> 200);
					} else {
						return CompletableFuture.completedFuture(400);
					}
				});
	}

	public CompletableFuture<Integer> deleteById(Integer id) {
		return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
				.thenCompose(r -> {
					if (r.isPresent()) {
						return deleteAsync(id).thenApply(v -> 200);
					} else {
						return CompletableFuture.completedFuture(400);
					}
				});
	}
}
