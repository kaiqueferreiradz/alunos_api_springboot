package com.projeto.alunosSpring.alunos;

public record DadosListaAluno(String nome, Turma turma) {
	
	public DadosListaAluno(Aluno aluno) {
		this(aluno.getNome(),aluno.getTurma());
	}

}
