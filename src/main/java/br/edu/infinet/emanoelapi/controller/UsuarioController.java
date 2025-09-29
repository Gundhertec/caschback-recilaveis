package br.edu.infinet.emanoelapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.infinet.emanoelapi.model.domain.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
	
	
	@GetMapping
	public Usuario obterUsuario() {
		Usuario usuario = new Usuario();
		usuario.setNome("Gundher");
		usuario.setInscricao (987);
		usuario.setCash (120.00);
		usuario.setAtivo (true);
		
	return usuario; 
	}
	
 
	
}
