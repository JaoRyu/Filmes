package com.oakCorp.films.controller;

import com.oakCorp.films.infrastructure.entities.Filmes;
import com.oakCorp.films.service.FilmesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/filmes")
public class FilmesController {
    private final FilmesService filmesService;

    @PostMapping
    public ResponseEntity<Void> adicionarFilme( @RequestBody Filmes filme) {
        filmesService.adicionarFilme(filme);
                return ResponseEntity.accepted().build();
    }


    @GetMapping
    public ResponseEntity<List<Filmes>> listarFilmes(){
        return ResponseEntity.ok(filmesService.listarFilmes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Filmes> buscarFilmePorId(@PathVariable (name = "id") Long id){
        return ResponseEntity.ok(filmesService.buscarFilmePorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFilmePorId(@PathVariable (name = "id") Long id){
        filmesService.deletarFilmePorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> alterarFilmesPorId(@PathVariable Long id,
                                                   @RequestBody Filmes Filmes){
        filmesService.alterarFilmesPorId(id, Filmes);
        return ResponseEntity.ok().build();
    }
}
