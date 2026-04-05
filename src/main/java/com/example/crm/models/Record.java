package com.example.crm.models;

import com.example.crm.dto.RecordDto;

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
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.node.ObjectNode;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Record {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@JdbcTypeCode(SqlTypes.JSON)
	@JsonDeserialize(as = ObjectNode.class)
	private ObjectNode valor;

	private LocalDateTime fechaCreacion;

	@ManyToOne
	private Metadatos metadatos;

	public Record(RecordDto recordDto) {
		ObjectMapper mapper = new ObjectMapper();
		this.valor = (ObjectNode) mapper.readTree(recordDto.getValor());
		this.fechaCreacion = LocalDateTime.now();
		Metadatos m = new Metadatos();
		m.setId(recordDto.getIdMetadatos());
	}

	public Record(RecordDto recordDto, Integer id) {
		ObjectMapper mapper = new ObjectMapper();
		this.valor = (ObjectNode) mapper.readTree(recordDto.getValor());
		this.fechaCreacion = LocalDateTime.now();
		Metadatos m = new Metadatos();
		m.setId(recordDto.getIdMetadatos());
		this.id = id;
	}
}
