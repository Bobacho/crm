package com.example.crm.services;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.example.crm.dto.OrganizacionDto;
import com.example.crm.models.Organizacion;
import com.example.crm.repositories.OrganizacionRepository;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrganizacionService {
  private final OrganizacionRepository repository;
  private final TransactionTemplate transactionTemplate;
  private final Executor dbExecutor;

  private AtomicInteger organizacionSize = new AtomicInteger(0);

  public Page<Organizacion> getAll(Pageable page) {
    return repository.findAll(page);
  }

  public Optional<Organizacion> getById(Integer id) {
    return repository.findById(id);
  }

  public CompletableFuture<Organizacion> saveAsync(Organizacion item) {
    return CompletableFuture.supplyAsync(() -> transactionTemplate.execute(status -> {
      try {
        this.organizacionSize.incrementAndGet();
        return repository.save(item);
      } catch (Exception e) {
        status.setRollbackOnly();
        this.organizacionSize.decrementAndGet();
        e.printStackTrace();
        throw e;
      }
    }), dbExecutor);
  }

  public int getSize() {
    return this.organizacionSize.get();
  }

  public CompletableFuture<Void> deleteAsync(Integer id) {
    return CompletableFuture.runAsync(() -> transactionTemplate.executeWithoutResult(status -> {
      try {
        repository.deleteById(id);
        this.organizacionSize.decrementAndGet();
      } catch (Exception e) {
        status.setRollbackOnly();
        this.organizacionSize.incrementAndGet();
        throw e;
      }
    }), dbExecutor);
  }

  public CompletableFuture<Integer> add(Organizacion item) {
    return saveAsync(item).thenApply(r -> 200).exceptionally(ex -> 500);
  }

  public CompletableFuture<Integer> editById(Integer id, OrganizacionDto dto) {
    return CompletableFuture.supplyAsync(() -> getById(id), dbExecutor)
        .thenCompose(r -> {
          if (r.isPresent()) {
            return saveAsync(new Organizacion(dto, id)).thenApply(res -> 200);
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
