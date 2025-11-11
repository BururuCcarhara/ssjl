package com.BD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BD.entity.UsuarioEntity;
import com.BD.repository.UsuarioRepository;

@Service
public class UsuarioService {
	  
	private final UsuarioRepository usuarioRepository;

	    @Autowired
	    public UsuarioService(UsuarioRepository usuarioRepository) {
	        this.usuarioRepository = usuarioRepository;
	    }

	    public List<UsuarioEntity> getAllUsuarios() {
	        return usuarioRepository.findAll();
	    }

	    public UsuarioEntity getUsuarioById(Long id) {
	        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);
	        return usuario.orElse(null);
	    }

	    public UsuarioEntity salvarUsuario(UsuarioEntity usuario) {
	        return usuarioRepository.save(usuario);
	    }

	    public UsuarioEntity updateUsuario(Long id, UsuarioEntity updatedUsuario) {
	        Optional<UsuarioEntity> existingUsuario = usuarioRepository.findById(id);
	        if (existingUsuario.isPresent()) {
	            updatedUsuario.setId(id);
	            return usuarioRepository.save(updatedUsuario);
	        }
	        return null;
	    }

	    public boolean deleteUsuario(Long id) {
	        Optional<UsuarioEntity> existingUsuario = usuarioRepository.findById(id);
	        if (existingUsuario.isPresent()) {
	            usuarioRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}
