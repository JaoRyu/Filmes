package com.oakCorp.films.service;


import com.oakCorp.films.infrastructure.entities.Diretor;
import com.oakCorp.films.infrastructure.repository.DiretorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class DiretorService {


    private final DiretorRepository diretorRepository;

    public void adicionarDiretor(Diretor diretor) {
        if (diretorRepository.existsByNome(diretor.getNome())) {
            throw new IllegalArgumentException("Já existe um diretor com este nome");
        }
        diretorRepository.save(diretor);
    }

    public Diretor buscarDiretorPorId(Long id){
        return diretorRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Diretor não encontrado pelo id" + id));
    }

    public List<Diretor> listarDiretores(){
        return diretorRepository.findAll();

    }

    @Transactional
    public void deletarFilmePorId(Long id){
        diretorRepository.deleteById(id);
    }

    public void alterarDiretoresPorId(Long id, Diretor diretor){
        Diretor diretor1 = buscarDiretorPorId(id);
        diretor1.setNome(diretor.getNome());
        diretor1.setGenero(diretor.getGenero());
        diretorRepository.save(diretor1);
    }
}
