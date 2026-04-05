package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.MercadoLibreCuentaDto;
import com.example.crm.models.MercadoLibreCuenta;
import com.example.crm.services.MercadoLibreCuentaService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/mercadolibrecuentas")
@RequiredArgsConstructor
public class MercadoLibreCuentaController {

  private final MercadoLibreCuentaService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getMercadoLibreCuentas() {
    ModelAndView model = new ModelAndView("mercadolibrecuentas/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getMercadoLibreCuentaById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("mercadolibrecuentas/get");
    Optional<MercadoLibreCuenta> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("mercadolibrecuentas/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addMercadoLibreCuentaView() {
    return new ModelAndView("mercadolibrecuentas/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addMercadoLibreCuenta(@ModelAttribute MercadoLibreCuentaDto item) {
    return service.add(new MercadoLibreCuenta(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibrecuentas");
          return new ModelAndView("mercadolibrecuentas/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editMercadoLibreCuentaView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("mercadolibrecuentas/edit");
    Optional<MercadoLibreCuenta> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/mercadolibrecuentas");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editMercadoLibreCuenta(@PathVariable Integer id,
      @ModelAttribute MercadoLibreCuentaDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibrecuentas");
          return new ModelAndView("mercadolibrecuentas/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteMercadoLibreCuenta(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibrecuentas");
          return new ModelAndView("mercadolibrecuentas/error");
        });
  }
}
