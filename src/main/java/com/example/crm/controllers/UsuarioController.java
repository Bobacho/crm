package com.example.crm.controllers;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.UsuarioDto;
import com.example.crm.models.Usuario;
import com.example.crm.services.UsuarioService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
  private final UsuarioService usuarioService;
  private final Set<String> permisos;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getUsuarios(@RequestParam Optional<Integer> organizacionId, Pageable page) {
    ModelAndView model = new ModelAndView("usuarios/index");
    List<Usuario> items = usuarioService.getAll(page, organizacionId);
    if (organizacionId.isPresent()) {
      model.addObject("organizacionId", organizacionId.get());
    }
    model.addObject("page", page.getPageNumber());
    model.addObject("size", usuarioService.getSize());
    model.addObject("items", items);

    return CompletableFuture.completedFuture(model);
  }

  @GetMapping("/{id}")
  public ModelAndView getUsuariosById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("usuarios/get");
    Optional<Usuario> item = usuarioService.getById(id);
    if (item.isPresent()) {
      Usuario usuario = item.get();
      model.addObject("item", usuario);
      return model;
    }
    model = new ModelAndView("usuarios/error");
    model.addObject("errorMessage", "No se encontro el usuario");
    return model;
  }

  @GetMapping("/add")
  public ModelAndView addUsuariosView(@RequestParam Optional<Integer> organizacionId) {
    ModelAndView model = new ModelAndView("usuarios/insert");
    model.addObject("permisos", permisos);
    if (organizacionId.isPresent()) {
      model.addObject("organizacionId", organizacionId.get());
    }
    return model;
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addUsuario(@ModelAttribute UsuarioDto item)
      throws InterruptedException, ExecutionException {
    ModelAndView model = new ModelAndView("redirect:/usuarios");
    Integer status = usuarioService.add(item);
    if (status == 200) {
      return CompletableFuture.completedFuture(model);
    }
    model = new ModelAndView("usuarios/error");
    model.addObject("errorMessage", "No se pudo insertar al usuario");
    return CompletableFuture.completedFuture(model);
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editUsuariosById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("usuarios/edit");
    Optional<Usuario> item = usuarioService.getById(id);
    if (item.isPresent()) {
      Usuario usuario = item.get();
      model.addObject("item", usuario);
      return model;
    }
    model = new ModelAndView("usuarios/error");
    model.addObject("error", "No se encontro el usuario");
    return model;
  }

  @PostMapping("/edit/{id}")
  public ModelAndView editUsuario(@PathVariable Integer id, @ModelAttribute UsuarioDto item)
      throws InterruptedException, ExecutionException {
    ModelAndView model = new ModelAndView("redirect:/usuarios");
    Integer status = usuarioService.editById(id, item).get();
    if (status == 200) {
      return model;
    }
    model = new ModelAndView("usuarios/error");
    return model;
  }

  @PostMapping("/delete/{id}")
  public ModelAndView deleteUsuario(@PathVariable Integer id) throws InterruptedException, ExecutionException {
    ModelAndView model = new ModelAndView("redirect:/usuarios");
    Integer status = usuarioService.deleteById(id).get();
    if (status == 200) {
      return model;
    }
    model = new ModelAndView("usuarios/error");
    return model;
  }
}
