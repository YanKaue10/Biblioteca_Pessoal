package com.projetos.Biblioteca_Pessoal.Repository;

import com.projetos.Biblioteca_Pessoal.Entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
