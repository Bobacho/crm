package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.concurrent.CompletableFuture;
import java.util.Optional;

import com.example.crm.dto.ApiDto;
import com.example.crm.models.Api;
import com.example.crm.services.ApiService;

@Controller
@RequestMapping("/apis")
@RequiredArgsConstructor
public class ApiController {

  private final ApiService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getApis() {
    ModelAndView model = new ModelAndView("apis/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getApiById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("apis/get");
    Optional<Api> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("apis/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addApiView() {
    return new ModelAndView("apis/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addApi(@ModelAttribute ApiDto item) {
    return service.add(new Api(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apis");
          return new ModelAndView("apis/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editApiView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("apis/edit");
    Optional<Api> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/apis");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editApi(@PathVariable Integer id, @ModelAttribute ApiDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apis");
          return new ModelAndView("apis/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteApi(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/apis");
          return new ModelAndView("apis/error");
        });
  }
}
