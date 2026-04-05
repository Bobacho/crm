package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataMetadatos {

    public static Metadatos create() {
        Metadatos item = new Metadatos();
        item.setId(1);
        item.setFechaCreacion(LocalDateTime.now());
        return item;
    }

    public static List<Metadatos> createList(int size) {
        List<Metadatos> list = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            Metadatos item = new Metadatos();
            item.setId(i);
            item.setFechaCreacion(LocalDateTime.now());
            list.add(item);
        }
        return list;
    }
}
