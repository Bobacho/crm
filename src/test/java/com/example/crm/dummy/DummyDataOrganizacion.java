package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataOrganizacion {

	public static Organizacion create() {
		Organizacion item = new Organizacion();
		item.setId(1);
		return item;
	}

	public static List<Organizacion> createList(int size) {
		List<Organizacion> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			Organizacion item = new Organizacion();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
