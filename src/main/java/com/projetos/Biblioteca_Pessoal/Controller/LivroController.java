package com.projetos.Biblioteca_Pessoal.Controller;

import com.projetos.Biblioteca_Pessoal.DTO.LivroDTO;
import com.projetos.Biblioteca_Pessoal.Service.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/livro")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LivroController {

   private final LivroService livroService;


    @PostMapping
    public ResponseEntity<LivroDTO> criarLivro(@RequestBody LivroDTO livroDTO){
        LivroDTO novoLivro = livroService.criarLivro(livroDTO);
        return ResponseEntity.ok(novoLivro);
    }

    @GetMapping
    public ResponseEntity<List<LivroDTO>> listarLivros(){
        return ResponseEntity.ok(livroService.listarLivros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(livroService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroDTO> atualizarLivro(@PathVariable Long id, @RequestBody LivroDTO livroDTO){
        LivroDTO atualizado = livroService.atualizarLivro(id, livroDTO);

        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id) {
        livroService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }


}
