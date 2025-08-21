package sp.senai.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sp.senai.sistema.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


}
