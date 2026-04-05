package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataExcel {

	public static Excel create() {
		Excel item = new Excel();
		item.setId(1);
		return item;
	}

	public static List<Excel> createList(int size) {
		List<Excel> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			Excel item = new Excel();
			item.setId(i);
			list.add(item);
		}
		return list;
	}
}
