package sp.senai.sistema.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sp.senai.sistema.model.Usuario;
import sp.senai.sistema.model.dto.UsuarioDTO;
import sp.senai.sistema.model.dto.UsuarioOutDTO;
import sp.senai.sistema.repository.UsuarioRepository;
import java.util.List.*;;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    @Autowired
    UsuarioRepository repo;
    
    @GetMapping
    public List<UsuarioOutDTO> buscar(){
        

        List<Usuario> lista = repo.findAll();
        
        List<UsuarioOutDTO> listaDTO = new ArrayList<>();
            for(Usuario usuario : lista){
                listaDTO.add(UsuarioOutDTO.toUsuarioOutDTO(usuario));
        }
        return listaDTO;
    }

    @PostMapping
    public UsuarioOutDTO inserir(@RequestBody Usuario inUsuario){
        repo.save(inUsuario);
        return  UsuarioOutDTO.toUsuarioOutDTO(inUsuario); 
    }



}
