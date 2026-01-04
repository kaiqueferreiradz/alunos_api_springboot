package com.projeto.alunosSpring.infra;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class TratarErros {
	
	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<?> erro404()
	{
		return ResponseEntity.notFound().build();
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class) 
	public ResponseEntity<?> erro400(MethodArgumentNotValidException ex)
	{
		var erro = ex.getFieldErrors();
		
		return ResponseEntity.badRequest().body(erro.stream().map(DadosErro::new).toList());
	}
	
	public record DadosErro(String campo, String mensagem)
	{
		public DadosErro(FieldError erro) {
			this(erro.getField(), erro.getDefaultMessage());
		}
		
	}

}
