package com.example.crm.controllers;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("")
public class HomeController {

  @GetMapping("")
  public CompletableFuture<ModelAndView> index() {
    // TODO realizar los graficos para el index
    return CompletableFuture.supplyAsync(() -> {
      return new ModelAndView("redirect:/usuarios");
    });
  }
}
