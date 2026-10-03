package com.novosiga.novosiga.repository;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import com.novosiga.novosiga.model.Aluno;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface AlunoRepository extends JpaRepository<Aluno, Integer>{

    @Query("""
           SELECT new com.novosiga.novosiga.dto.AlunoCursoDTO(
               a.nomeAluno,
               c.nomeCurso
           )
           FROM Aluno a
           JOIN a.curso c
           ORDER BY c.nomeCurso, a.nomeAluno
           """)
    List<AlunoCursoDTO> listarAlunosPorCurso();

}
