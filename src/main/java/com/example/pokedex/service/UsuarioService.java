package com.example.pokedex.service;

import com.example.pokedex.model.Usuario;
import com.example.pokedex.repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll(); // AHORA SÍ va a Oracle
    }

    public Usuario saveUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario); // INSERT / UPDATE en Oracle
    }

    public Usuario getUsuarioByUsername(String username) {
        return usuarioRepository.findById(username)
                .orElse(null); // SELECT por PK
    }

    public Usuario updateUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario); // mismo save, actualiza
    }

    public String deleteUsuario(String username) {
        usuarioRepository.deleteById(username); // DELETE en Oracle
        return "Usuario eliminado";
    }

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.pokedex.repository.PokemonRepository pokemonRepository;

    public com.example.pokedex.model.Pokemon capturePokemon(String username,
            com.example.pokedex.model.Pokemon pokemon) {
        Usuario usuario = getUsuarioByUsername(username);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        // Save pokemon if not exists (or update)
        com.example.pokedex.model.Pokemon savedPokemon = pokemonRepository.save(pokemon);

        // Add to user's list
        usuario.getPokemons().add(savedPokemon);
        usuarioRepository.save(usuario);

        return savedPokemon;
    }

    public List<com.example.pokedex.model.Pokemon> getCapturedPokemons(String username) {
        Usuario usuario = getUsuarioByUsername(username);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }
        return usuario.getPokemons();
    }
}
