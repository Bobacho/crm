package com.example.crm.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MetadatosDto {
  private String nombre;
  private String catalogo;
  private String permisos;
  private LocalDateTime fechaCreacion;
  private Integer organizacionId;
}
