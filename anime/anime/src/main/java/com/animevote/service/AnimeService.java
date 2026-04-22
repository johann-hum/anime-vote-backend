package com.animevote.service;

import com.animevote.entities.AnimeEntity;
import com.animevote.repositories.AnimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnimeService {

    @Autowired
    private AnimeRepository animeRepository;

    public List<AnimeEntity> obtenerTodos() {
        return animeRepository.findAll();
    }

    public AnimeEntity sumarVoto(Long id) {
        AnimeEntity anime = animeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el anime con ID: " + id));

        anime.setVotos(anime.getVotos() + 1);
        return animeRepository.save(anime);
    }
}