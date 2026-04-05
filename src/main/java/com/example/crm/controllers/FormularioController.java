package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.FormularioDto;
import com.example.crm.models.Formulario;
import com.example.crm.services.FormularioService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/formularios")
@RequiredArgsConstructor
public class FormularioController {

  private final FormularioService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getFormularios() {
    ModelAndView model = new ModelAndView("formularios/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getFormularioById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("formularios/get");
    Optional<Formulario> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("formularios/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addFormularioView() {
    return new ModelAndView("formularios/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addFormulario(@ModelAttribute FormularioDto item) {
    return service.add(new Formulario(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/formularios");
          return new ModelAndView("formularios/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editFormularioView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("formularios/edit");
    Optional<Formulario> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/formularios");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editFormulario(@PathVariable Integer id, @ModelAttribute FormularioDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/formularios");
          return new ModelAndView("formularios/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteFormulario(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/formularios");
          return new ModelAndView("formularios/error");
        });
  }
}
