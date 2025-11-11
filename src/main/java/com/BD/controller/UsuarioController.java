package com.BD.controller;
import java.util.List;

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

import com.BD.entity.UsuarioEntity;
import com.BD.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "usuario", description = "API REST DE GERENCIAMENTO DE USUÁRIOS")
@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	private final UsuarioService serviceUsuario;

    public UsuarioController(UsuarioService serviceUsuario) {
    	this.serviceUsuario = serviceUsuario;
    }

    @GetMapping("/{id}")
    @Operation (summary = "Localizar usuário por ID")
    public ResponseEntity<UsuarioEntity> buscaPorId(@PathVariable Long id) {
        UsuarioEntity usuario = serviceUsuario.getUsuarioById(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    @Operation (summary = "Apresenta todos os usuário")
    public ResponseEntity<List<UsuarioEntity>> buscaTodos() {
        List<UsuarioEntity> usuarios = serviceUsuario.getAllUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    @Operation (summary = "Apresenta todos os usuários")
    public ResponseEntity<UsuarioEntity> salvar(@RequestBody @Valid UsuarioEntity usuario) {
        UsuarioEntity salvo = serviceUsuario.salvarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation (summary = "Alterar um usuário")
    public ResponseEntity<UsuarioEntity> atualizar(@PathVariable Long id, @RequestBody UsuarioEntity usuario) {
        UsuarioEntity atualizado = serviceUsuario.updateUsuario(id, usuario);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation (summary = "Exclui um usuário")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean apagado = serviceUsuario.deleteUsuario(id);
        if (apagado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
