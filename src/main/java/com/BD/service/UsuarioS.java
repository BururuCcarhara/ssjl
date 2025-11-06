package com.BD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BD.entity.UsuarioE;
import com.BD.repository.UsuarioR;

@Service
public class UsuarioS {
	  
	private final UsuarioR usuarioRepository;

	    @Autowired
	    public UsuarioS(UsuarioR usuarioRepository) {
	        this.usuarioRepository = usuarioRepository;
	    }

	    public List<UsuarioE> getAllUsuarios() {
	        return usuarioRepository.findAll();
	    }

	    public UsuarioE getUsuarioById(Long id) {
	        Optional<UsuarioE> usuario = usuarioRepository.findById(id);
	        return usuario.orElse(null);
	    }

	    public UsuarioE salvarUsuario(UsuarioE usuario) {
	        return usuarioRepository.save(usuario);
	    }

	    public UsuarioE updateUsuario(Long id, UsuarioE updatedUsuario) {
	        Optional<UsuarioE> existingUsuario = usuarioRepository.findById(id);
	        if (existingUsuario.isPresent()) {
	            updatedUsuario.setId(id);
	            return usuarioRepository.save(updatedUsuario);
	        }
	        return null;
	    }

	    public boolean deleteUsuario(Long id) {
	        Optional<UsuarioE> existingUsuario = usuarioRepository.findById(id);
	        if (existingUsuario.isPresent()) {
	            usuarioRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}
