package com.example.crm.models;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.catalina.User;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.crm.dto.UsuarioDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

@Table(name = "Usuario", indexes = {
		@Index(name = "nombreUsuarioIdx", columnList = "nombreUsuario")
})
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario implements UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String nombreUsuario;

	private String password;

	@JdbcTypeCode(SqlTypes.JSON_ARRAY)
	private ArrayNode permisos;

	@ManyToOne
	private Organizacion organizacion;

	public Usuario(UsuarioDto usuario) {
		this.nombreUsuario = usuario.getNombreUsuario();
		this.password = usuario.getPassword();
		ObjectMapper mapper = new ObjectMapper();

		this.permisos = mapper.createArrayNode();
		for (String permiso : usuario.getPermisos().split(",")) {
			this.permisos.add(permiso);
		}
	}

	public Usuario(UsuarioDto usuario, Integer id) {
		this.id = id;
		this.nombreUsuario = usuario.getNombreUsuario();
		this.password = usuario.getPassword();
		ObjectMapper mapper = new ObjectMapper();

		this.permisos = mapper.createArrayNode();
		for (String permiso : usuario.getPermisos().split(",")) {
			this.permisos.add(permiso);
		}
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		List<GrantedAuthority> authorities = new ArrayList<>();
		permisos.forEach(p -> {
			authorities.add(new SimpleGrantedAuthority(p.asString()));
		});
		return authorities;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getUsername'");
	}
}
