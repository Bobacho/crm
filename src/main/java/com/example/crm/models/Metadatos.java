package com.example.crm.models;

import com.example.crm.dto.MetadatosDto;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

@Entity
@Data
@Table(name = "Metadatos", indexes = { @Index(name = "nombreIdxMetadatos", columnList = "nombre") })
@AllArgsConstructor
@NoArgsConstructor
public class Metadatos {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String nombre;
  private String catalogo;
  @JdbcTypeCode(SqlTypes.JSON_ARRAY)
  private ArrayNode permisos;
  private LocalDateTime fechaCreacion;

  @ManyToOne
  private Organizacion organizacion;

  // @OneToMany(fetch = FetchType.EAGER)
  // private List<Record> records;

  // @OneToMany
  // private List<Formulario> formularios;

  public Metadatos(MetadatosDto metadatoDto) {
    this.nombre = metadatoDto.getNombre();
    this.catalogo = metadatoDto.getCatalogo();
    this.fechaCreacion = metadatoDto.getFechaCreacion();

    ObjectMapper mapper = new ObjectMapper();

    this.permisos = mapper.createArrayNode();
    for (String permiso : metadatoDto.getPermisos().split(",")) {
      this.permisos.add(permiso);
    }
  }

  public Metadatos(MetadatosDto metadatoDto, Integer id) {
    this.id = id;
    this.nombre = metadatoDto.getNombre();
    this.catalogo = metadatoDto.getCatalogo();
    this.fechaCreacion = metadatoDto.getFechaCreacion();
    ObjectMapper mapper = new ObjectMapper();

    this.permisos = mapper.createArrayNode();
    for (String permiso : metadatoDto.getPermisos().split(",")) {
      this.permisos.add(permiso);
    }
  }

}
