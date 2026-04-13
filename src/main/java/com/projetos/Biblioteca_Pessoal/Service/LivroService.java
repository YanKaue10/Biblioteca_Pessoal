package com.projetos.Biblioteca_Pessoal.Service;

import com.projetos.Biblioteca_Pessoal.DTO.LivroDTO;
import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import com.projetos.Biblioteca_Pessoal.Entity.Livro;
import com.projetos.Biblioteca_Pessoal.Mapper.LivroMapper;
import com.projetos.Biblioteca_Pessoal.Repository.AutorRepository;
import com.projetos.Biblioteca_Pessoal.Repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;
    private final AutorRepository autorRepository;

    public LivroDTO criarLivro(LivroDTO livroDTO){

       Autor autor = autorRepository.findById(livroDTO.autorId()).
               orElseThrow(()-> new RuntimeException("Autor não encontrado!"));

       Livro livro = new Livro();
       livro.setNomeLivro(livroDTO.nomeLivro());
       livro.setDescricao(livroDTO.descricao());
       livro.setDataInicio(livroDTO.dataInicio());
       livro.setDataFim(livroDTO.dataFim());
       livro.setStatusLivro(livroDTO.statusLivro());
       livro.setAutor(autor);

        Livro salvo = livroRepository.save(livro);

        return livroMapper.livroDto(salvo);
    }


    public List<LivroDTO> listarLivros(){
        List<Livro> livros = livroRepository.findAll();
        List<LivroDTO> livrosDto = new ArrayList<>();

        for (Livro livro : livros){
            LivroDTO dto = livroMapper.livroDto(livro);
            livrosDto.add(dto);
        }
        return livrosDto;
    }

    public LivroDTO buscarPorId(Long id){
       Livro livro =  livroRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Livro com " + id + " não encontrado"));

        return  livroMapper.livroDto(livro);
    }

    public LivroDTO atualizarLivro(Long id, LivroDTO livroDTO){
        Livro livro =  livroRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Livro com " + id + " não encontrado"));
        livro.setNomeLivro(livroDTO.nomeLivro());
        livro.setDescricao(livroDTO.descricao());
        livro.setStatusLivro(livroDTO.statusLivro());

        Livro atualizado = new Livro();

        return livroMapper.livroDto(atualizado);
    }

    public void deletarLivro(Long id){
        livroRepository.deleteById(id);
    }

}
