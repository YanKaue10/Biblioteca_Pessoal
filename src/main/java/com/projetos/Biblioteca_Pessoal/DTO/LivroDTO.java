package com.projetos.Biblioteca_Pessoal.DTO;

import com.projetos.Biblioteca_Pessoal.Enum.StatusLivro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LivroDTO(

        Long id,

        @NotBlank(message = "Nome do livro é obrigatório")
        String nomeLivro,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        LocalDate dataInicio,
        LocalDate dataFim,

        @NotNull(message = "Status é obrigatório")
        StatusLivro statusLivro,

        @NotNull(message = "Autor é obrigatório")
        Long autorId) {


    }
