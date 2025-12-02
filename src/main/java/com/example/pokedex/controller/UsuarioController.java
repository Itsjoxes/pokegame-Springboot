package com.example.pokedex.controller;

import com.example.pokedex.model.Usuario;
import com.example.pokedex.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public List<Usuario> getUsuarios() {
        return usuarioService.getUsuarios();
    }

    @PostMapping("/usuarios")
    public ResponseEntity<Usuario> createUsuario(@Valid @RequestBody Usuario usuario) {
        Usuario saved = usuarioService.saveUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/usuarios/{username}")
    public ResponseEntity<Usuario> getUsuarioByUsername(@PathVariable String username) {
        Usuario u = usuarioService.getUsuarioByUsername(username);
        if (u == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(u);
    }

    @PutMapping("/usuarios")
    public ResponseEntity<Usuario> updateUsuario(@Valid @RequestBody Usuario usuario) {
        Usuario existing = usuarioService.getUsuarioByUsername(usuario.getUsername());
        if (existing == null)
            return ResponseEntity.notFound().build();
        Usuario updated = usuarioService.updateUsuario(usuario);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/usuarios/{username}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable String username) {
        Usuario existing = usuarioService.getUsuarioByUsername(username);
        if (existing == null)
            return ResponseEntity.notFound().build();
        usuarioService.deleteUsuario(username);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/usuarios/{username}/pokemons")
    public ResponseEntity<com.example.pokedex.model.Pokemon> capturePokemon(@PathVariable String username,
            @RequestBody com.example.pokedex.model.Pokemon pokemon) {
        try {
            com.example.pokedex.model.Pokemon captured = usuarioService.capturePokemon(username, pokemon);
            return ResponseEntity.ok(captured);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/usuarios/{username}/pokemons")
    public ResponseEntity<List<com.example.pokedex.model.Pokemon>> getCapturedPokemons(@PathVariable String username) {
        try {
            List<com.example.pokedex.model.Pokemon> pokemons = usuarioService.getCapturedPokemons(username);
            return ResponseEntity.ok(pokemons);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}