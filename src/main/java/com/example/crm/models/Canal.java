package com.example.crm.models;

import com.example.crm.dto.CanalDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Canal {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String nombre;
  private String link;
  private Integer categoria;

  @ManyToOne
  private Metadatos metadatos;

  public Canal(CanalDto canalDto) {
    // TODO realizar el constructor
  }

  public Canal(CanalDto canalDto, Integer id) {

  }
}
