package com.projetos.Biblioteca_Pessoal.Mapper;

import com.projetos.Biblioteca_Pessoal.DTO.LivroDTO;
import com.projetos.Biblioteca_Pessoal.Entity.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(source = "autor.id", target = "autorId")
    LivroDTO livroDto(Livro livro);
}
