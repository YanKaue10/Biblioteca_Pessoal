package com.projetos.Biblioteca_Pessoal.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "autores")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_Autor", nullable = false)
    private String nomeAutor;

    @OneToMany(mappedBy = "autor")
    @JsonIgnore
    private List<Livro> livros;




}
