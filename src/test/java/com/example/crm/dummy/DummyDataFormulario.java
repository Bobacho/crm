package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataFormulario {

    public static Formulario create() {
        Formulario item = new Formulario();
        item.setId(1);
        item.setFechaCreacion(LocalDateTime.now());
        return item;
    }

    public static List<Formulario> createList(int size) {
        List<Formulario> list = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            Formulario item = new Formulario();
            item.setId(i);
            item.setFechaCreacion(LocalDateTime.now());
            list.add(item);
        }
        return list;
    }
}
