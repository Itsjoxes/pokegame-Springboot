package com.example.pokedex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "USUARIO")

public class Usuario {

    @Id
    @NotBlank(message = "El username es obligatorio")
    @Column(name = "NOMBRE_USU")
    private String username;

    @Column(name = "NOMBRECOMPLETO_USU")
    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombre;

    @Column(name = "EMAIL_USU")
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email inválido")
    private String email;

    @Column(name = "CONTRASENA_USU")
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    @JsonProperty("contrasena")
    private String contrasena;

    @jakarta.persistence.ManyToMany(fetch = jakarta.persistence.FetchType.EAGER)
    @jakarta.persistence.JoinTable(name = "USUARIO_POKEMON", joinColumns = @jakarta.persistence.JoinColumn(name = "NOMBRE_USU"), inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "ID_POKEMON"))
    private java.util.List<Pokemon> pokemons = new java.util.ArrayList<>();

}
