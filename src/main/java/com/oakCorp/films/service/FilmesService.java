package com.oakCorp.films.service;


import com.oakCorp.films.infrastructure.entities.Filmes;
import com.oakCorp.films.infrastructure.repository.DiretorRepository;
import com.oakCorp.films.infrastructure.repository.FilmesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmesService {

    @Autowired
    private final FilmesRepository filmesRepository;
    @Autowired

    private final DiretorRepository diretorRepository;

    public void adicionarFilme(Filmes filme){
        filmesRepository.save(filme);

    }

    public Filmes buscarFilmePorId(Long id){
        return filmesRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Filme não encontrado pelo id" + id));

    }

    public List<Filmes> listarFilmes(){
        return filmesRepository.findAll();
    }

    @Transactional
    public void deletarFilmePorId(Long id){
        filmesRepository.deleteById(id);
    }

    public void alterarFilmesPorId(Long id, Filmes filmes){
        Filmes filme = buscarFilmePorId(id);
        filme.setNome(filmes.getNome());
        filme.setGenero(filmes.getGenero());
        filme.setAnoLancamento(filmes.getAnoLancamento());
        filmesRepository.save(filme);
    }

}
