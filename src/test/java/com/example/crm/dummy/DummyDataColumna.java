package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataColumna {

    public static Columna create() {
        Columna item = new Columna();
        item.setId(1);
        item.setFechaCreacion(LocalDateTime.now());
        return item;
    }

    public static List<Columna> createList(int size) {
        List<Columna> list = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            Columna item = new Columna();
            item.setId(i);
            item.setFechaCreacion(LocalDateTime.now());
            list.add(item);
        }
        return list;
    }
}
