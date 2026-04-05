package com.example.crm.models;

import com.example.crm.dto.MercadoLibreIdDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MercadoLibreId {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String idProducto;

  public MercadoLibreId(MercadoLibreIdDto mercadoLibreIdDto) {
    // TODO realizar constructor
  }

  public MercadoLibreId(MercadoLibreIdDto mercadoLibreIdDto, Integer id) {

  }
}
