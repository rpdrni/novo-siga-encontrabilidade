package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario save(Usuario usuario){
        usuario.setSenhaUsuario(passwordEncoder.encode(usuario.getSenhaUsuario()));

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Usuario findById(Integer id){
        return usuarioRepository.findById(id).orElse(null);
    }

    public boolean loginExiste(String login) {
        return usuarioRepository.findByLoginUsuario(login).isPresent();
    }
}
