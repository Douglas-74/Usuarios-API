package com.company.UsuariosAPI.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.UsuariosAPI.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	// Optional puede no encontrar un usuario con el email proporcionado,
	// ignorando mayúsculas y minúsculas
	Optional<Usuario> findByEmailIgnoreCase(String email);
}