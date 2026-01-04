package com.projeto.alunosSpring.alunos;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

public record DadosAdicionarAluno( @NotBlank String nome, @Enumerated Turma turma) {

}
