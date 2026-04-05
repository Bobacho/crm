package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataGrafica {

    public static Grafica create() {
        Grafica item = new Grafica();
        item.setId(1);
        item.setFechaCreacion(LocalDateTime.now());
        return item;
    }

    public static List<Grafica> createList(int size) {
        List<Grafica> list = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            Grafica item = new Grafica();
            item.setId(i);
            item.setFechaCreacion(LocalDateTime.now());
            list.add(item);
        }
        return list;
    }
}
