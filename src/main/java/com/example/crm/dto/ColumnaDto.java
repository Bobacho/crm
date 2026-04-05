package com.example.crm.dto;

import java.time.LocalDateTime;

import com.example.crm.enums.Tipo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ColumnaDto {
  private String nombre;
  private Tipo tipo;
  private Integer idMetadata;
  private String permisos;
  private LocalDateTime fechaCreacion;
}
