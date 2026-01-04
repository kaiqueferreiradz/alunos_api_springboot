package com.projeto.alunosSpring.alunos;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Valid;

@Entity(name = "alunos")
@Table(name = "Aluno")
public class Aluno {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	@Enumerated(EnumType.STRING)
	private Turma turma;
	
	
	public Aluno(DadosAdicionarAluno dados) {
		this.nome = dados.nome();
		this.turma = dados.turma();
		
	}
	
	public Aluno() {
		
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Turma getTurma() {
		return turma;
	}
	public void setTurma(Turma turma) {
		this.turma = turma;
	}

	public void atualizaDados(@Valid DadosAtualizaAluno dados) {
		if(dados.nome() != null) this.nome = dados.nome();
		if(dados.turma() != null) this.turma = dados.turma();		
	}

}
