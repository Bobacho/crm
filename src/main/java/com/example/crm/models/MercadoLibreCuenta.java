package com.example.crm.models;

import com.example.crm.dto.MercadoLibreCuentaDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class MercadoLibreCuenta {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String link;
  private String token;

  public MercadoLibreCuenta(MercadoLibreCuentaDto mercadoLibreCuentaDto) {
    // TODO realizar constructor
  }

  public MercadoLibreCuenta(MercadoLibreCuentaDto mercadoLibreCuentaDto, Integer id) {

  }
}
