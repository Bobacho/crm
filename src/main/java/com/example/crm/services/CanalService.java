package com.example.crm.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.example.crm.dto.CanalDto;
import com.example.crm.models.Canal;
import com.example.crm.repositories.CanalRepository;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CanalService {
  private final CanalRepository repository;
  private final TransactionTemplate transactionTemplate;
  private final Executor dbExecutor;

  public List<Canal> getAll() {
    return repository.findAll();
  }

  public Optional<Canal> getById(Integer id) {
    return repository.findById(id);
  }

  public CompletableFuture<Canal> saveAsync(Canal item) {
    return CompletableFuture.supplyAsync(() -> transactionTemplate.execute(status -> {
      try {
        return repository.save(item);
      } catch (Exception e) {
        status.setRollbackOnly();
        throw e;
      }
    }), dbExecutor);
  }

  public CompletableFuture<Void> deleteAsync(Integer id) {
    return CompletableFuture.runAsync(() -> transactionTemplate.executeWithoutResult(status -> {
      try {
        repository.deleteById(id);
      } catch (Exception e) {
        status.setRollbackOnly();
        throw e;
      }
    }), dbExecutor);
  }

  public CompletableFuture<Integer> add(Canal item) {
    return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);
  }

  public CompletableFuture<Integer> editById(Integer id, CanalDto dto) {
    return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
        .thenCompose(r -> {
          if (r.isPresent()) {
            return saveAsync(new Canal(dto, id)).thenApply(res -> 200);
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
