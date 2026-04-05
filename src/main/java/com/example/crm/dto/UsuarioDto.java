package com.example.crm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UsuarioDto {
  private String nombreUsuario;
  private String password;
  private Integer organizacionId;
  private String permisos;
}
