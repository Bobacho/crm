package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.ApiColumnaDto;
import com.example.crm.models.ApiColumna;
import com.example.crm.services.ApiColumnaService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/apicolumnas")
@RequiredArgsConstructor
public class ApiColumnaController {

  private final ApiColumnaService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getApiColumnas() {
    ModelAndView model = new ModelAndView("apicolumnas/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getApiColumnaById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("apicolumnas/get");
    Optional<ApiColumna> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("apicolumnas/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addApiColumnaView() {
    return new ModelAndView("apicolumnas/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addApiColumna(@ModelAttribute ApiColumnaDto item) {
    return service.add(new ApiColumna(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apicolumnas");
          return new ModelAndView("apicolumnas/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editApiColumnaView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("apicolumnas/edit");
    Optional<ApiColumna> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/apicolumnas");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editApiColumna(@PathVariable Integer id, @ModelAttribute ApiColumnaDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apicolumnas");
          return new ModelAndView("apicolumnas/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteApiColumna(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apicolumnas");
          return new ModelAndView("apicolumnas/error");
        });
  }
}
