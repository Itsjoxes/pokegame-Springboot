package com.example.pokedex.repository;

import com.example.pokedex.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    // No necesitas escribir nada más, JpaRepository ya trae findAll, save, delete,
    // etc.
    java.util.Optional<Usuario> findByUsernameIgnoreCase(String username);
}
