package com.example.crm.bean;

import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class PermisosBean {
  @Bean
  public Set<String> permisos() {
    return Set.of(
        "CREATE_ORGANIZACION",
        "EDIT_ORGANIZACION",
        "DELETE_ORGANIZACION",
        "VIEW_ORGANIZACION");
  }
}
