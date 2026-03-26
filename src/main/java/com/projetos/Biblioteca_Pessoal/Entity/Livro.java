package com.projetos.Biblioteca_Pessoal.Entity;

import com.projetos.Biblioteca_Pessoal.Enum.StatusLivro;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "livros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_Livro", nullable = false)
    private String nomeLivro;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false, name = "data_Inicio")//coloquei nullable false, pois ele tem que informar pelo menos o dia que comecou, mesmo não terminando
    private LocalDate dataInicio;

    @Column(name = "data_Fim")
    private LocalDate dataFim;

    @Enumerated(EnumType.STRING)
    private StatusLivro statusLivro;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

}
