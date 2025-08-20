package com.alura.challenger.challenger_forum.repositories;

import com.alura.challenger.challenger_forum.domain.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
