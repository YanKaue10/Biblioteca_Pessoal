package com.projetos.Biblioteca_Pessoal.Service;

import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import com.projetos.Biblioteca_Pessoal.Entity.Livro;
import com.projetos.Biblioteca_Pessoal.Repository.AutorRepository;
import com.projetos.Biblioteca_Pessoal.Repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Livro criarLivro(Livro livro) {
        Autor autor = autorRepository.findById(livro.getAutor().getId())
                .orElseThrow(() -> new RuntimeException("Autor com id não encontrado"));
        livro.setAutor(autor);
        return livroRepository.save(livro);
    }

    public List<Livro> listarLivros(){
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id){
       return livroRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Livro com " + id + " não encontrado"));
    }

    public Livro atualizarLivro(Long id, Livro livroAtualizado){
        Livro livro = buscarPorId(id);

        livro.setNomeLivro(livroAtualizado.getNomeLivro());
        livro.setDescricao(livroAtualizado.getDescricao());
        livro.setStatusLivro(livroAtualizado.getStatusLivro());

        return livroRepository.save(livro);
    }

    public void deletarLivro(Long id){
        livroRepository.deleteById(id);
    }
}
