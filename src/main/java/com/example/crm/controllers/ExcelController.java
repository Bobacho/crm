package com.example.crm.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.example.crm.dto.ExcelDto;
import com.example.crm.models.Excel;
import com.example.crm.services.ExcelService;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Controller
@RequestMapping("/excels")
@RequiredArgsConstructor
public class ExcelController {

  private final ExcelService service;

  @GetMapping("")
  public CompletableFuture<ModelAndView> getExcels() {
    ModelAndView model = new ModelAndView("excels/index");
    return CompletableFuture.supplyAsync(() -> {
      model.addObject("items", service.getAll());
      return model;
    });
  }

  @GetMapping("/{id}")
  public ModelAndView getExcelById(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("excels/get");
    Optional<Excel> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("excels/error").addObject("errorMessage", "No encontrado");
  }

  @GetMapping("/add")
  public ModelAndView addExcelView() {
    return new ModelAndView("excels/insert");
  }

  @PostMapping("/add")
  public CompletableFuture<ModelAndView> addExcel(@ModelAttribute ExcelDto item) {
    return service.add(new Excel(item))
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/excels");
          return new ModelAndView("excels/error").addObject("errorMessage", "Error al insertar");
        });
  }

  @GetMapping("/edit/{id}")
  public ModelAndView editExcelView(@PathVariable Integer id) {
    ModelAndView model = new ModelAndView("excels/edit");
    Optional<Excel> item = service.getById(id);
    if (item.isPresent()) {
      model.addObject("item", item.get());
      return model;
    }
    return new ModelAndView("redirect:/excels");
  }

  @PostMapping("/edit/{id}")
  public CompletableFuture<ModelAndView> editExcel(@PathVariable Integer id, @ModelAttribute ExcelDto item) {
    return service.editById(id, item)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/excels");
          return new ModelAndView("excels/error");
        });
  }

  @PostMapping("/delete/{id}")
  public CompletableFuture<ModelAndView> deleteExcel(@PathVariable Integer id) {
    return service.deleteById(id)
        .thenApply(status -> {
          if (status == 200)
            return new ModelAndView("redirect:/excels");
          return new ModelAndView("excels/error");
        });
  }
}
