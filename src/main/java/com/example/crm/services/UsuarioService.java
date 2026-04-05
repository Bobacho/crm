package com.example.crm.services;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.example.crm.dto.UsuarioDto;
import com.example.crm.models.Organizacion;
import com.example.crm.models.Usuario;
import com.example.crm.repositories.OrganizacionRepository;
import com.example.crm.repositories.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UserDetailsService {
	private final UsuarioRepository repository;
	private final OrganizacionRepository organizacionRepository;
	private final TransactionTemplate transactionTemplate;
	private final Executor dbExecutor;
	private AtomicInteger size = new AtomicInteger(0);

	public int getSize() {
		return this.size.get();
	}

	public List<Usuario> getAll(Pageable page, Optional<Integer> organizacionId) {
		if (!organizacionId.isPresent()) {
			Page<Usuario> items = repository.findAll(page);
			return items.toList();
		}
		Page<Usuario> items = repository.findByOrganizacionId(page, organizacionId.get());
		return items.toList();
	}

	public Optional<Usuario> getById(Integer id) {
		Optional<Usuario> item = repository.findById(id);
		return item;
	}

	public List<Usuario> saveSyncAll(List<Usuario> usuarios) {
		return transactionTemplate.execute(status -> {
			try {
				size.addAndGet(usuarios.size());
				return this.repository.saveAll(usuarios);
			} catch (Exception e) {
				status.setRollbackOnly();
				size.addAndGet(-usuarios.size());
				throw e;
			}
		});
	}

	public CompletableFuture<Usuario> saveAsync(Usuario item) {
		return CompletableFuture.supplyAsync(() -> {
			return transactionTemplate.execute(status -> {
				try {
					size.incrementAndGet();
					return this.repository.save(item);
				} catch (Exception e) {
					status.setRollbackOnly();
					size.decrementAndGet();
					throw e;
				}
			});
		}, dbExecutor);
	}

	public CompletableFuture<Void> deleteAsync(Integer id) {
		return CompletableFuture.runAsync(() -> {
			transactionTemplate.executeWithoutResult(status -> {
				try {
					this.repository.deleteById(id);
					this.size.decrementAndGet();
				} catch (Exception e) {
					status.setRollbackOnly();
					this.size.incrementAndGet();
					throw e;
				}
			});
		}, dbExecutor);
	}

	public Integer add(UsuarioDto item) throws InterruptedException, ExecutionException {
		Optional<Organizacion> organizacionOpt = this.organizacionRepository.findById(item.getOrganizacionId());
		if (!organizacionOpt.isPresent()) {
			return 400;
		}
		Organizacion organizacion = organizacionOpt.get();
		Usuario usuario = new Usuario(item);
		usuario.setOrganizacion(organizacion);
		saveAsync(usuario).get();
		return 200;
	}

	public Integer add(UsuarioDto item, Integer id) throws InterruptedException, ExecutionException {
		Optional<Organizacion> organizacionOpt = this.organizacionRepository.findById(item.getOrganizacionId());
		if (!organizacionOpt.isPresent()) {
			return 400;
		}
		Organizacion organizacion = organizacionOpt.get();
		Usuario usuario = new Usuario(item, id);
		usuario.setOrganizacion(organizacion);
		saveAsync(usuario).get();
		return 200;
	}

	public CompletableFuture<Integer> editById(Integer id, UsuarioDto item) {
		return CompletableFuture.supplyAsync(() -> getById(id))
				.thenApply(r -> {
					if (r.isPresent()) {
						try {
							add(item, id);
						} catch (InterruptedException | ExecutionException e) {
							e.printStackTrace();
						}
						return 200;
					} else {
						return 400;
					}
				});
	}

	public CompletableFuture<Integer> deleteById(Integer id) {
		return CompletableFuture.supplyAsync(() -> getById(id))
				.thenApply(r -> {
					if (r.isPresent()) {
						try {
							deleteAsync(id).get();
							size.decrementAndGet();
							return 200;
						} catch (InterruptedException | ExecutionException e) {
							e.printStackTrace();
							size.incrementAndGet();
							return 500;
						}
					} else {
						return 400;
					}
				});
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Usuario> usuario = repository.findByNombreUsuario(username);
		if (!usuario.isPresent()) {
			throw new UsernameNotFoundException("Usuario no encontrado");
		}
		return usuario.get();
	}
}
