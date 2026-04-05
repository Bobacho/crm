package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataMercadoLibreId {

	public static MercadoLibreId create() {
		MercadoLibreId item = new MercadoLibreId();
		item.setId(1);
		return item;
	}

	public static List<MercadoLibreId> createList(int size) {
		List<MercadoLibreId> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			MercadoLibreId item = new MercadoLibreId();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
