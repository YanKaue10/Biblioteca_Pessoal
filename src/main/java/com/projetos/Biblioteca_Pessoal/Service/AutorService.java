package com.projetos.Biblioteca_Pessoal.Service;

import com.projetos.Biblioteca_Pessoal.DTO.AutorDTO;
import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import com.projetos.Biblioteca_Pessoal.Mapper.AutorMapper;
import com.projetos.Biblioteca_Pessoal.Repository.AutorRepository;
import com.projetos.Biblioteca_Pessoal.Repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {


    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public AutorDTO criarAutor(AutorDTO autorDTO){
        Autor autor = new Autor();
        autor.setNomeAutor(autorDTO.nomeAutor());

        Autor salvar = autorRepository.save(autor);
        return autorMapper.autorDto(salvar);
    }

        public List<AutorDTO> listarAutor(){
        List<Autor> autores = autorRepository.findAll();
        List<AutorDTO> autoresDTO = new ArrayList<>();

        for (Autor autor : autores){
            AutorDTO dto = autorMapper.autorDto(autor);
            autoresDTO.add(dto);
        }
        return autoresDTO;

        }

        public AutorDTO buscarPorId(Long id){
            Autor autor = autorRepository.findById(id).orElseThrow(()->
                    new RuntimeException("Autor com id " + id + "não encontrado"));
            return autorMapper.autorDto(autor);
        }

        public void deletarAutor(Long id){
        autorRepository.deleteById(id);
    }
       public AutorDTO atualizarAutor(Long id, AutorDTO autorDTO){
           Autor autor = autorRepository.findById(id).orElseThrow(()->
                   new RuntimeException("Autor com id " + id + "não encontrado"));
           autor.setNomeAutor(autorDTO.nomeAutor());

           Autor atualizado = autorRepository.save(autor);

           return autorMapper.autorDto(atualizado);
       }

}
