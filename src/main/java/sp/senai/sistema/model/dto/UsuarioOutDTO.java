package sp.senai.sistema.model.dto;

import sp.senai.sistema.model.Usuario;

public class UsuarioOutDTO {
    
    private Long id;
    private String nome;
    private String login;

    // Construtor
    public UsuarioOutDTO(Long id, String nome, String login) {
        this.id = id;
        this.nome = nome;
        this.login = login;
    }

    // Métodos Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    // Método para converter de Usuario para UsuarioOutDTO
    public static UsuarioOutDTO toUsuarioOutDTO(Usuario usuario) {
        return new UsuarioOutDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getLogin()
        );
    }
}
