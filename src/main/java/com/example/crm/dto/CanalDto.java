package com.example.crm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CanalDto {
  private String nombre;
  private String link;
  private Integer categoria;
  private Integer idMetadatos;
}
