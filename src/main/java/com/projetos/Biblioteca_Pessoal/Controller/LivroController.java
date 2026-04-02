package com.projetos.Biblioteca_Pessoal.Controller;

import com.projetos.Biblioteca_Pessoal.Entity.Livro;
import com.projetos.Biblioteca_Pessoal.Service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/livro")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LivroController {

    public final LivroService livroService;

    @GetMapping
    public ResponseEntity<List<Livro>> listarLivros(){
        return ResponseEntity.ok(livroService.listarLivros());
    }

    @PostMapping
    public ResponseEntity<Livro> criarLivro(@RequestBody Livro livro){
        return ResponseEntity.ok(livroService.criarLivro(livro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizarLivro(@PathVariable Long id, @RequestBody Livro livroAtualizado){
        Livro livro = livroService.atualizarLivro(id, livroAtualizado);

        return ResponseEntity.ok(livro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivros(@PathVariable Long id) {
        livroService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }


}
