package com.example.crm.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormularioDto {
  private String nombre;
  private String permisos;
  private String htmlUrl;
  private LocalDateTime fechaCreacion;
  private Integer idMetadata;
}
