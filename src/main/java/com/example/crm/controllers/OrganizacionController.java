package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.OrganizacionDto;
import com.example.crm.models.Organizacion;
import com.example.crm.services.OrganizacionService;

import java.util.concurrent.CompletableFuture;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/organizacions")
@RequiredArgsConstructor
public class OrganizacionController {

  private final OrganizacionService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getOrganizacions(Pageable page) {
    ModelAndView model = new ModelAndView("organizacions/index");
    return CompletableFuture.supplyAsync(() -> {
      List<Organizacion> items = service.getAll(page).toList();
      model.addObject("items", items);
      model.addObject("size", this.service.getSize());
      model.addObject("page", page.getPageNumber());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getOrganizacionById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("organizacions/get");
    Optional<Organizacion> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("organizacions/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addOrganizacionView() {
    return new ModelAndView("organizacions/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addOrganizacion(@ModelAttribute OrganizacionDto item) {
    return service.add(new Organizacion(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/organizacions");
          return new ModelAndView("organizacions/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editOrganizacionView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("organizacions/edit");
    Optional<Organizacion> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/organizacions");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editOrganizacion(@PathVariable Integer id,
      @ModelAttribute OrganizacionDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/organizacions");
          return new ModelAndView("organizacions/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteOrganizacion(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/organizacions");
          return new ModelAndView("organizacions/error");
        });
  }
}
