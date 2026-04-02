package com.projetos.Biblioteca_Pessoal.Service;

import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import com.projetos.Biblioteca_Pessoal.Repository.AutorRepository;
import com.projetos.Biblioteca_Pessoal.Repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;

   public List<Autor> criarAutores(List<Autor> autor){
       return autorRepository.saveAll(autor);
   }
   public Autor criarAutor(Autor autor){
       return autorRepository.save(autor);
   }

public List<Autor> listarAutor(){
       return autorRepository.findAll();
}

    public Autor buscarAutorPorid(Long id){
       return autorRepository.findById(id).orElseThrow(() ->
           new RuntimeException("Autor com id" + id + "não encontrado!" ));
}

    public void deletarAutor(Long id){
        autorRepository.deleteById(id);
    }
    public Autor atualizarAutor(Long id, Autor autorAtualizado){
       Autor autor = autorRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Autor não encontrado"));

        autor.setNomeAutor(autorAtualizado.getNomeAutor());
        return autorRepository.save(autor);
   }
}
