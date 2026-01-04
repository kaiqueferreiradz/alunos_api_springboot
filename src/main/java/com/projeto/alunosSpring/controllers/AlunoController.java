package com.projeto.alunosSpring.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.projeto.alunosSpring.alunos.Aluno;
import com.projeto.alunosSpring.alunos.AlunosRepository;
import com.projeto.alunosSpring.alunos.DadosAdicionarAluno;
import com.projeto.alunosSpring.alunos.DadosAlualizaAlunoRetorno;
import com.projeto.alunosSpring.alunos.DadosAtualizaAluno;
import com.projeto.alunosSpring.alunos.DadosListaAluno;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
	
	@Autowired
	private AlunosRepository repository;
	
	@PostMapping
	@Transactional
	public ResponseEntity<DadosAlualizaAlunoRetorno> adicionar(@RequestBody @Valid DadosAdicionarAluno dados, UriComponentsBuilder uriBuilder)
	{
		var aluno = new Aluno(dados);
		repository.save(aluno);
		
		var uri = uriBuilder.path("/aluno/{id}").buildAndExpand(aluno.getId()).toUri();
		
		return ResponseEntity.created(uri).body(new DadosAlualizaAlunoRetorno(aluno));
	}
	
	@GetMapping
	public ResponseEntity<List<DadosListaAluno>> listar()
	{
		var lista = repository.findAll().stream().map(DadosListaAluno::new).toList();
		
		return ResponseEntity.ok(lista);
	}
	
	@PutMapping
	@Transactional
	public ResponseEntity<DadosAlualizaAlunoRetorno> atualizar(@RequestBody @Valid DadosAtualizaAluno dados)
	{
		var aluno = repository.getReferenceById(dados.id());
		aluno.atualizaDados(dados);
		
		return ResponseEntity.ok(new DadosAlualizaAlunoRetorno(aluno));
	}
	
	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<Void> excluir(@PathVariable Long id)
	{
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
	
	
	
	
	

}
