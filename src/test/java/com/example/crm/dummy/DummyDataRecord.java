package com.example.crm.dummy;

import com.example.crm.models.*;
import com.example.crm.models.Record;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.*;

public class DummyDataRecord {

	public static Record create() {
		com.example.crm.dto.RecordDto dto = new com.example.crm.dto.RecordDto();
		dto.setIdMetadatos(1);
		dto.setValor("{\"test\": \"data\"}");
		Record item = new Record(dto);
		return item;
	}

	public static List<Record> createList(int size) {
		List<Record> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			com.example.crm.dto.RecordDto dto = new com.example.crm.dto.RecordDto();
			dto.setIdMetadatos(1);
			list.add(new Record(dto));
		}
		return list;
	}
}
