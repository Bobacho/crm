package com.example.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiDto {
  private String nombre;
  private String link;
  private String body;
  private String authentication;
}
