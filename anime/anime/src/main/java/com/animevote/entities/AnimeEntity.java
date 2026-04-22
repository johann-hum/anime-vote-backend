package com.animevote.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "animes")
public class AnimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int votos;

    // Constructor vacío (Obligatorio para que Spring/JPA funcione)
    public AnimeEntity() {
    }

    // Constructor con parámetros
    public AnimeEntity(String nombre, int votos) {
        this.nombre = nombre;
        this.votos = votos;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVotos() {
        return votos;
    }

    public void setVotos(int votos) {
        this.votos = votos;
    }
}