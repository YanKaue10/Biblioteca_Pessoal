package com.projetos.Biblioteca_Pessoal.Controller;

import com.projetos.Biblioteca_Pessoal.DTO.AutorDTO;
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
    public ResponseEntity<AutorDTO> criarAutor(@RequestBody  AutorDTO autorDTO){
        AutorDTO novoAutor = autorService.criarAutor(autorDTO);
       return ResponseEntity.ok(novoAutor);

    }
    @GetMapping
    public ResponseEntity<List<AutorDTO>> listarAutores(){
        return ResponseEntity.ok(autorService.listarAutor());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> listarPorId(@PathVariable Long id){
        return ResponseEntity.ok(autorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorDTO> atualizarAutor(@PathVariable Long id,
                                                   @RequestBody AutorDTO autorDTO){

        AutorDTO atualizado = autorService.atualizarAutor(id, autorDTO);

        return ResponseEntity.ok(atualizado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAutor(@PathVariable Long id){
        autorService.deletarAutor(id);
        return ResponseEntity.noContent().build();
    }

}
