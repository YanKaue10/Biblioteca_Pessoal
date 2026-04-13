package com.projetos.Biblioteca_Pessoal.DTO;

import jakarta.validation.constraints.NotBlank;

public record AutorDTO(
        Long id,
        @NotBlank(message = "O nome do autor é obrigatório")
        String nomeAutor) {

}
