package com.example.crm.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

import com.example.crm.dto.ColumnaDto;
import com.example.crm.enums.Tipo;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Columna {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String nombre;
  private Tipo tipo;
  @JdbcTypeCode(SqlTypes.JSON_ARRAY)
  private ArrayNode permisos;
  private LocalDateTime fechaCreacion;

  @ManyToOne
  private Metadatos metadatos;

  public Columna(ColumnaDto columnaDto) {
    this.nombre = columnaDto.getNombre();
    this.tipo = columnaDto.getTipo();
    ObjectMapper mapper = new ObjectMapper();
    this.permisos = mapper.createArrayNode();
    for (String permiso : columnaDto.getPermisos().split(",")) {
      this.permisos.add(permiso);
    }
  }

  public Columna(ColumnaDto columnaDto, Integer id) {
    this.id = id;
    this.nombre = columnaDto.getNombre();
    this.tipo = columnaDto.getTipo();
    ObjectMapper mapper = new ObjectMapper();
    this.permisos = mapper.createArrayNode();
    for (String permiso : columnaDto.getPermisos().split(",")) {
      this.permisos.add(permiso);
    }
  }
}
