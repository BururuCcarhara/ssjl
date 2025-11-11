package com.BD.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.BD.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository <UsuarioEntity, Long>{

}