package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.MercadoLibreIdDto;
import com.example.crm.models.MercadoLibreId;
import com.example.crm.services.MercadoLibreIdService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/mercadolibreids")
@RequiredArgsConstructor
public class MercadoLibreIdController {

  private final MercadoLibreIdService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getMercadoLibreIds() {
    ModelAndView model = new ModelAndView("mercadolibreids/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getMercadoLibreIdById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("mercadolibreids/get");
    Optional<MercadoLibreId> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("mercadolibreids/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addMercadoLibreIdView() {
    return new ModelAndView("mercadolibreids/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addMercadoLibreId(@ModelAttribute MercadoLibreIdDto item) {
    return service.add(new MercadoLibreId(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibreids");
          return new ModelAndView("mercadolibreids/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editMercadoLibreIdView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("mercadolibreids/edit");
    Optional<MercadoLibreId> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/mercadolibreids");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editMercadoLibreId(@PathVariable Integer id,
      @ModelAttribute MercadoLibreIdDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibreids");
          return new ModelAndView("mercadolibreids/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteMercadoLibreId(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/mercadolibreids");
          return new ModelAndView("mercadolibreids/error");
        });
  }
}
