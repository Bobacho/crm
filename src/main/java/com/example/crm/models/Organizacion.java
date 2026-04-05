package com.example.crm.models;

import java.io.IOException;
import com.example.crm.dto.OrganizacionDto;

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
public class Organizacion {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String nombre;

  public Organizacion(OrganizacionDto organizacionDto) {
    this.nombre = organizacionDto.getNombre();
  }

  public Organizacion(OrganizacionDto organizacionDto, Integer id) {
    this.id = id;
    this.nombre = organizacionDto.getNombre();
  }
}
