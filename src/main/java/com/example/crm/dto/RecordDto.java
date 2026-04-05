package com.example.crm.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.JsonNode;

@Data
@NoArgsConstructor
public class RecordDto {
  private String valor;
  private LocalDateTime fechaCreacion;
  private Integer idMetadatos;
}
