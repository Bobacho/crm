package com.example.crm.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.example.crm.dto.GraficaDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.node.ArrayNode;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Grafica {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String nombre;
  @JdbcTypeCode(SqlTypes.JSON_ARRAY)
  private ArrayNode permisos;

  private LocalDateTime fechaCreacion;
  private String htmlUrl;

  public Grafica(GraficaDto graficaDto) {
    // TODO realizar constructor
  }

  public Grafica(GraficaDto graficaDto, Integer id) {
    // TODO realizar constructor
  }
}
