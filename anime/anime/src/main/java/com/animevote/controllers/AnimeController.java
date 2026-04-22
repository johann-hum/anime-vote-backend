package com.animevote.controllers;

import com.animevote.entities.AnimeEntity;
import com.animevote.service.AnimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/animes")
public class AnimeController {

    @Autowired
    private AnimeService animeService;

    @GetMapping
    public List<AnimeEntity> listar() {
        return animeService.obtenerTodos();
    }

    @PostMapping("/{id}/votar")
    public AnimeEntity votar(@PathVariable Long id) {
        return animeService.sumarVoto(id);
    }
}