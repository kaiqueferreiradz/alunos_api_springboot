package com.projeto.alunosSpring.alunos;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizaAluno(@NotNull Long id, String nome, Turma turma) {

}
