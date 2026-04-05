package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.GraficaDto;
import com.example.crm.models.Grafica;
import com.example.crm.services.GraficaService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/graficas")
@RequiredArgsConstructor
public class GraficaController {

  private final GraficaService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getGraficas() {
    ModelAndView model = new ModelAndView("graficas/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getGraficaById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("graficas/get");
    Optional<Grafica> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("graficas/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addGraficaView() {
    return new ModelAndView("graficas/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addGrafica(@ModelAttribute GraficaDto item) {
    return service.add(new Grafica(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/graficas");
          return new ModelAndView("graficas/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editGraficaView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("graficas/edit");
    Optional<Grafica> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/graficas");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editGrafica(@PathVariable Integer id, @ModelAttribute GraficaDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/graficas");
          return new ModelAndView("graficas/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteGrafica(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/graficas");
          return new ModelAndView("graficas/error");
        });
  }
}
