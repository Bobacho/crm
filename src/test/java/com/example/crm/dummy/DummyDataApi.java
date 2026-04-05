package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataApi {

	public static Api create() {
		Api item = new Api();
		item.setId(1);
		return item;
	}

	public static List<Api> createList(int size) {
		List<Api> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			Api item = new Api();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
