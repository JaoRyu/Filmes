package com.oakCorp.films.infrastructure.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Filmes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name= "nome")
    private String nome;
    @Column(name= "anoLancamento")
    private Integer anoLancamento;
    @Column(name = "gênero")
    private String genero;
    @ManyToOne
    @JoinColumn(name= "diretor_id")
    private Diretor diretor;
}
