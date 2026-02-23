package com.List.To_Do.service;

import com.List.To_Do.repository.UsuarioRepository;
import com.List.To_Do.dto.UsuarioDTO;
import com.List.To_Do.entities.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public UsuarioDTO criarUsuario(UsuarioDTO dto) {
        Usuario user = new Usuario(dto);
        usuarioRepository.save(user);
        UsuarioDTO udto = new UsuarioDTO(user);
        return udto;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(long id) {
        return usuarioRepository.findById(id).get();
    }

    public void deletarUsuario(long id) {
        usuarioRepository.deleteById(id);
    }

}