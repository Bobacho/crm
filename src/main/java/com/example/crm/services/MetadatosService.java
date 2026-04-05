package com.example.crm.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import java.util.Optional;

import com.example.crm.repositories.*;
import com.example.crm.models.*;
import com.example.crm.dto.*;

@Service
@RequiredArgsConstructor
public class MetadatosService {
  private final MetadatosRepository repository;
  private final TransactionTemplate transactionTemplate;
  private final Executor dbExecutor;
  private AtomicInteger size = new AtomicInteger(0);

  public int getSize() {
    return size.get();
  }

  public List<Metadatos> getAll(Pageable page, Optional<Integer> organizacionId) {
    if (!organizacionId.isPresent()) {
      return repository.findAll(page).toList();
    }
    return repository.findByOrganizacionId(page, organizacionId.get()).toList();
  }

  public Optional<Metadatos> getById(Integer id) {
    return repository.findById(id);
  }

  public CompletableFuture<Metadatos> saveAsync(Metadatos item) {
    return CompletableFuture.supplyAsync(() -> transactionTemplate.execute(status -> {
      try {
        size.incrementAndGet();
        return repository.save(item);
      } catch (Exception e) {
        size.decrementAndGet();
        status.setRollbackOnly();
        throw e;
      }
    }), dbExecutor);
  }

  public CompletableFuture<Void> deleteAsync(Integer id) {
    return CompletableFuture.runAsync(() -> transactionTemplate.executeWithoutResult(status -> {
      try {
        repository.deleteById(id);
        size.decrementAndGet();
      } catch (Exception e) {
        status.setRollbackOnly();
        size.incrementAndGet();
        throw e;
      }
    }), dbExecutor);
  }

  public CompletableFuture<Integer> add(Metadatos item) {
    return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);
  }

  public CompletableFuture<Integer> editById(Integer id, MetadatosDto dto) {
    return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
        .thenCompose(r -> {
          if (r.isPresent()) {
            return saveAsync(new Metadatos(dto, id)).thenApply(res -> 200);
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
