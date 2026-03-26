package com.projetos.Biblioteca_Pessoal.Repository;

import com.projetos.Biblioteca_Pessoal.Entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor,Long> {
}
