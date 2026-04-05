package com.example.crm.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GraficaDto {
  private String nombre;
  private String permisos;
  private LocalDateTime fechaCreacion;
  private Integer idMetadata;
  private String htmlUrl;
}
