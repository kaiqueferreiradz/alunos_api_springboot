package com.projeto.alunosSpring.alunos;

public record DadosAlualizaAlunoRetorno(Long id, String nome, Turma turma) {
	
	public DadosAlualizaAlunoRetorno(Aluno aluno)
	{
		this(aluno.getId(), aluno.getNome(), aluno.getTurma());
	}

}
