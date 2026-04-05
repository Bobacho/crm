package com.example.crm.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.example.crm.dto.FormularioDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.node.ArrayNode;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Formulario {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String nombre;
  @JdbcTypeCode(SqlTypes.JSON_ARRAY)
  private ArrayNode permisos;
  private String htmlUrl;
  private LocalDateTime fechaCreacion;

  @ManyToOne
  private Metadatos metadatos;

  public Formulario(FormularioDto formularioDto) {
    // TODO realizar constructor
  }

  public Formulario(FormularioDto formularioDto, Integer id) {
    // TODO realizar constructor
  }
}
