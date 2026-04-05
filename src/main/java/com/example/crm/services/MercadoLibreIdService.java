package com.example.crm.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.example.crm.dto.MercadoLibreIdDto;
import com.example.crm.models.MercadoLibreId;
import com.example.crm.repositories.MercadoLibreIdRepository;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MercadoLibreIdService {
  private final MercadoLibreIdRepository repository;
  private final TransactionTemplate transactionTemplate;
  private final Executor dbExecutor;

  public List<MercadoLibreId> getAll() {
    return repository.findAll();
  }

  public Optional<MercadoLibreId> getById(Integer id) {
    return repository.findById(id);
  }

  public CompletableFuture<MercadoLibreId> saveAsync(MercadoLibreId item) {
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

  public CompletableFuture<Integer> add(MercadoLibreId item) {
    return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);
  }

  public CompletableFuture<Integer> editById(Integer id, MercadoLibreIdDto dto) {
    return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
        .thenCompose(r -> {
          if (r.isPresent()) {
            return saveAsync(new MercadoLibreId(dto, id)).thenApply(res -> 200);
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
