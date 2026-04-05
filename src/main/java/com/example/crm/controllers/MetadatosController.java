package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.concurrent.CompletableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.crm.services.*;
import com.example.crm.models.Metadatos;
import com.example.crm.models.Organizacion;
import com.example.crm.dto.MetadatosDto;

@Controller
@RequestMapping("/metadatoss")
@RequiredArgsConstructor
public class MetadatosController {

  private final MetadatosService service;
  private final Set<String> permisos;
  private final OrganizacionService organizacionService;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getMetadatoss(@RequestParam Optional<Integer> organizacionId, Pageable page) {
    ModelAndView model = new ModelAndView("metadatoss/index");
    return CompletableFuture.supplyAsync(() -> {
      List<Metadatos> items = service.getAll(page, organizacionId);
      if (organizacionId.isPresent()) {
        model.addObject("organizacionId", organizacionId.get());
      }
      model.addObject("items", items);
      model.addObject("page", page.getPageNumber());
      model.addObject("size", service.getSize());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getMetadatosById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("metadatoss/get");
    Optional<Metadatos> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("metadatoss/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addMetadatosView(@RequestParam Optional<Integer> organizacionId) {
    ModelAndView model = new ModelAndView("metadatoss/insert");
    if (organizacionId.isPresent()) {
      model.addObject("organizacionId", organizacionId.get());
    }
    model.addObject("permisos", permisos);
    return model;
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addMetadatos(@ModelAttribute MetadatosDto item) {
    Metadatos metadatos = new Metadatos(item);
    if (item.getOrganizacionId() != null) {
      Optional<Organizacion> organizacionDto = organizacionService.getById(item.getOrganizacionId());
      if (organizacionDto.isPresent()) {
        metadatos.setOrganizacion(organizacionDto.get());
      }
    }
    return service.add(new Metadatos(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/metadatoss");
          return new ModelAndView("metadatoss/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editMetadatosView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("metadatoss/edit");
    Optional<Metadatos> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/metadatoss");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editMetadatos(@PathVariable Integer id, @ModelAttribute MetadatosDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/metadatoss");
          return new ModelAndView("metadatoss/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteMetadatos(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/metadatoss");
          return new ModelAndView("metadatoss/error");
        });
  }
}
