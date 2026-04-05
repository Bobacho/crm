package com.example.crm.models;

import com.example.crm.dto.ApiColumnaDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ApiColumna {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String nombre;
  private String idProducto;

  public ApiColumna(ApiColumnaDto dto) {
    // TODO realizar constructor
  }

  public ApiColumna(ApiColumnaDto dto, Integer id) {

  }
}
