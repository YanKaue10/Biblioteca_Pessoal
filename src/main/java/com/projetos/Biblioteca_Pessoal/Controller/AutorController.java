package com.projetos.Biblioteca_Pessoal.Controller;

import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import com.projetos.Biblioteca_Pessoal.Service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/autor")
@RequiredArgsConstructor

public class AutorController {

    private final AutorService autorService;

    @PostMapping
    public ResponseEntity<Autor> criarAutor(@RequestBody Autor autor){
       Autor novoAutor = autorService.criarAutor(autor);
       return ResponseEntity.ok(novoAutor);
    }
    @PostMapping("/autores")
    public ResponseEntity<List<Autor>> criarAutores(@RequestBody List<Autor> autores){
        return ResponseEntity.ok(autorService.criarAutores(autores));
    }

    @GetMapping
    public ResponseEntity<List<Autor>> listarAutores(){
        return ResponseEntity.ok(autorService.listarAutor());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAutor(@PathVariable Long id){
        autorService.deletarAutor(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Autor> atualizarAutor(@PathVariable Long id,
                                                @RequestBody Autor autor){
        Autor autorAtualizado = autorService.atualizarAutor(id, autor);
        return ResponseEntity.ok(autorAtualizado);
    }
}
