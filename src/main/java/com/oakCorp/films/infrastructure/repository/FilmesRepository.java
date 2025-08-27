package com.oakCorp.films.infrastructure.repository;

import com.oakCorp.films.infrastructure.entities.Filmes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FilmesRepository extends JpaRepository<Filmes, Long> {
}
