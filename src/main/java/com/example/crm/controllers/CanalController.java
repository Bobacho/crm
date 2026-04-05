package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.CanalDto;
import com.example.crm.models.Canal;
import com.example.crm.services.CanalService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/canals")
@RequiredArgsConstructor
public class CanalController {

  private final CanalService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getCanals() {
    ModelAndView model = new ModelAndView("canals/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getCanalById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("canals/get");
    Optional<Canal> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("canals/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addCanalView() {
    return new ModelAndView("canals/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addCanal(@ModelAttribute CanalDto item) {
    return service.add(new Canal(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/canals");
          return new ModelAndView("canals/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editCanalView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("canals/edit");
    Optional<Canal> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/canals");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editCanal(@PathVariable Integer id, @ModelAttribute CanalDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/canals");
          return new ModelAndView("canals/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteCanal(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/canals");
          return new ModelAndView("canals/error");
        });
  }
}
