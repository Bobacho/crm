package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataCanal {

	public static Canal create() {
		Canal item = new Canal();
		item.setId(1);
		return item;
	}

	public static List<Canal> createList(int size) {
		List<Canal> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			Canal item = new Canal();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
