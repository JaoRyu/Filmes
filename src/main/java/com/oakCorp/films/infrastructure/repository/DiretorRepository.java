package com.oakCorp.films.infrastructure.repository;

import com.oakCorp.films.infrastructure.entities.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    boolean existsByNome(String nome);
}
