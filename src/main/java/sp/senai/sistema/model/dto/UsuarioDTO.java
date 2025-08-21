package sp.senai.sistema.model.dto;

import java.util.UUID;

import sp.senai.sistema.model.Usuario;

public class UsuarioDTO {
	
	private Long id;
	private String nome;
	private String login;
	private String senha;
	
	public UsuarioDTO(Long id, String nome, String login, String senha) {
		this.id = id;
		this.nome = nome;
		this.login = login;
		this.senha = senha;
	}
	
	

	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getSenha() {
		return senha;
	}



	public void setSenha(String senha) {
		this.senha = senha;
	}



	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}
	
	public Usuario toUsuario() {
		
		return new Usuario(
				this.getId(),
				this.getNome(),
				this.getLogin(),
				this.getSenha());
	}
	
	public static UsuarioDTO toUsuarioDto(Usuario usuario) {
		
		return new UsuarioDTO(
				usuario.getId(),
				usuario.getNome(),
				usuario.getLogin(),
				usuario.getSenha());
	}
	

}