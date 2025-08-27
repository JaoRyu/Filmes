package com.oakCorp.films.controller;


import com.oakCorp.films.infrastructure.entities.Diretor;
import com.oakCorp.films.service.DiretorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/diretores")
public class DiretorController {

    private final DiretorService diretorService;
    @PostMapping
    public ResponseEntity<Void> adicionarDiretor(@RequestBody Diretor diretor) {
        diretorService.adicionarDiretor(diretor);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<Diretor>> listarDiretores(){
        return ResponseEntity.ok(diretorService.listarDiretores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Diretor> buscarDiretorPorId(@PathVariable(name = "id") Long id){
        return ResponseEntity.ok(diretorService.buscarDiretorPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deletarDiretorPorId(@PathVariable(name = "id") Long id){
       diretorService.deletarFilmePorId(id);
       return ResponseEntity.ok().build();

    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> alterarDiretorPorId(@PathVariable Long id,
                                    @RequestBody Diretor Diretor){
        diretorService.alterarDiretoresPorId(id, Diretor);
        return ResponseEntity.ok().build();
    }
}
