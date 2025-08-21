package com.company.UsuariosAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.UsuariosAPI.model.Usuario;
import com.company.UsuariosAPI.repository.UsuarioRepository;

@CrossOrigin(origins = "http://localhost:4200/")
@RestController
@RequestMapping("api/usuarios")
public class UsuarioController {
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@GetMapping
	public List<Usuario> listar() {
		return usuarioRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Usuario listarXID(@PathVariable Long id) {
		return usuarioRepository.findById(id).orElseThrow();
	}
	

	@PostMapping("/crear")
	public Usuario crear(@RequestBody Usuario usuario) {
		return usuarioRepository.save(usuario);
	}
	
	@PutMapping("/{id}")
	public Usuario actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
		Usuario user = usuarioRepository.findById(id).orElseThrow();
		user.setNombre(usuario.getNombre());
		user.setEmail(usuario.getEmail());
		user.setPassword(usuario.getPassword());
		user.setEdad(usuario.getEdad());
		user.setSexo(usuario.getSexo());
		user.setModificado(usuario.getModificado());
		return usuarioRepository.save(user);
	}
	
	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable Long id) {
		usuarioRepository.deleteById(id);
	}
}
