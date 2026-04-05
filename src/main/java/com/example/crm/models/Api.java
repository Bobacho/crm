package com.example.crm.models;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.example.crm.dto.ApiDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.node.ObjectNode;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Api {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String nombre;
	private String link;
	@JdbcTypeCode(SqlTypes.JSON)
	@JsonDeserialize(as = ObjectNode.class)
	private ObjectNode body;
	private String authentication;

	public Api(ApiDto dto) {
		// TODO realizar constructor
	}

	public Api(ApiDto dto, Integer id) {

	}
}
