package com.BD.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BD.entity.UsuarioE;
import com.BD.service.UsuarioS;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	private final UsuarioS serviceUsuario;

    @Autowired
    public UsuarioController(UsuarioS serviceUsuario) {
    	this.serviceUsuario = serviceUsuario;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioE> buscaPorId(@PathVariable Long id) {
        UsuarioE usuario = serviceUsuario.getUsuarioById(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<UsuarioE>> buscaTodos() {
        List<UsuarioE> usuarios = serviceUsuario.getAllUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    public ResponseEntity<UsuarioE> salvar(@RequestBody @Valid UsuarioE usuario) {
        UsuarioE salvo = serviceUsuario.salvarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioE> atualizar(@PathVariable Long id, @RequestBody UsuarioE usuario) {
        UsuarioE atualizado = serviceUsuario.updateUsuario(id, usuario);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean apagado = serviceUsuario.deleteUsuario(id);
        if (apagado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
