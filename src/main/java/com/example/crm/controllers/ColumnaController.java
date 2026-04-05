package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.concurrent.CompletableFuture;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.crm.models.Columna;
import com.example.crm.models.Metadatos;
import com.example.crm.services.ColumnaService;
import com.example.crm.services.MetadatosService;
import com.example.crm.dto.ColumnaDto;

@Controller
@RequestMapping("/columnas")
@RequiredArgsConstructor
public class ColumnaController {

  private final ColumnaService service;
  private final MetadatosService metadatosService;

  private final Set<String> permisos;
  private final Set<String> tipos;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getColumnas(@RequestParam Optional<Integer> metadatosId) {
    ModelAndView model = new ModelAndView("columnas/index");
    return CompletableFuture.supplyAsync(() -> {
      List<Columna> items = service.getAll();
      if (metadatosId.isPresent()) {
        items = items.stream().filter(i -> i.getMetadatos().getId().equals(metadatosId.get())).toList();
        model.addObject("metadatosId", metadatosId.get());
      }
      model.addObject("items", items);
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getColumnaById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("columnas/get");
    Optional<Columna> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("columnas/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addColumnaView(@RequestParam Optional<Integer> metadatosId) {
    ModelAndView model = new ModelAndView("columnas/insert");
    model.addObject("tipos", tipos);
    model.addObject("permisos", permisos);
    if (metadatosId.isPresent()) {
      model.addObject("metadatosId", metadatosId.get());
    }
    return model;
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addColumna(@ModelAttribute ColumnaDto item) {
    Columna columna = new Columna(item);
    if (item.getIdMetadata() != null) {
      Optional<Metadatos> metadatosOpt = this.metadatosService.getById(item.getIdMetadata());
      if (metadatosOpt.isPresent()) {
        columna.setMetadatos(metadatosOpt.get());
      }
    }
    return service.add(columna)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/columnas");
          return new ModelAndView("columnas/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editColumnaView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("columnas/edit");
    Optional<Columna> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/columnas");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editColumna(@PathVariable Integer id, @ModelAttribute ColumnaDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/columnas");
          return new ModelAndView("columnas/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteColumna(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/columnas");
          return new ModelAndView("columnas/error");
        });
  }
}
