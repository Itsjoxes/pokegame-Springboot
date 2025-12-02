package com.example.pokedex.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "POKEMON")
public class Pokemon {

    @Id
    @Column(name = "ID_POKEMON")
    private Long id;

    @Column(name = "NOMBRE_POKEMON")
    private String nombre;

    @Column(name = "URL_IMAGEN")
    private String urlImagen;
}
