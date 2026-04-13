package com.projetos.Biblioteca_Pessoal.Mapper;

import com.projetos.Biblioteca_Pessoal.DTO.AutorDTO;
import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    AutorDTO autorDto(Autor autor);
    Autor toEntity(AutorDTO autorDTO);
}
