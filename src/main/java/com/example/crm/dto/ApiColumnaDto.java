package com.example.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiColumnaDto {
  private String nombre;
  private String idProducto;
  private Integer idColumna;
  private Integer idApi;
}
