package com.example.crm.dummy;

import com.example.crm.models.*;
import java.time.LocalDateTime;
import java.util.*;

public class DummyDataUsuario {

	public static Usuario create() {
		com.example.crm.dto.UsuarioDto dto = new com.example.crm.dto.UsuarioDto();
		dto.setNombreUsuario("testuser");
		dto.setPassword("password123");
		dto.setPermisos("read,write");
		Usuario item = new Usuario(dto);
		return item;
	}

	public static List<Usuario> createList(int size) {
		List<Usuario> list = new ArrayList<>();
		for (int i = 1; i <= size; i++) {
			com.example.crm.dto.UsuarioDto dto = new com.example.crm.dto.UsuarioDto();
			dto.setNombreUsuario("user" + i);
			dto.setPassword("pass" + i);
			dto.setPermisos("read");
			list.add(new Usuario(dto));
		}
		return list;
	}
}
