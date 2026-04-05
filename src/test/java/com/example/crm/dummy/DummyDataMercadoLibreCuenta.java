package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataMercadoLibreCuenta {

	public static MercadoLibreCuenta create() {
		MercadoLibreCuenta item = new MercadoLibreCuenta();
		item.setId(1);
		return item;
	}

	public static List<MercadoLibreCuenta> createList(int size) {
		List<MercadoLibreCuenta> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			MercadoLibreCuenta item = new MercadoLibreCuenta();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
