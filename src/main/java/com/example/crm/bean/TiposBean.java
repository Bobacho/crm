package com.example.crm.bean;

import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class TiposBean {

  @Bean
  public Set<String> tipos() {
    return Set.of(
        "INTEGER", "STRING", "DATE", "FLOAT");
  }
}
