package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataApiColumna {

	public static ApiColumna create() {
		ApiColumna item = new ApiColumna();
		item.setId(1);
		return item;
	}

	public static List<ApiColumna> createList(int size) {
		List<ApiColumna> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			ApiColumna item = new ApiColumna();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
