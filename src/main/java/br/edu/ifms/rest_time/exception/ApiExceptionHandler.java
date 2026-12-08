package br.edu.ifms.rest_time.exception;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.dao.DataIntegrityViolationException;
import br.edu.ifms.rest_time.exception.RecursoNaoEncontradoException;
import br.edu.ifms.rest_time.exception.ApiExceptionHandler.ErroResposta;

@RestControllerAdvice
public class ApiExceptionHandler {
	
	@ExceptionHandler(RecursoNaoEncontradoException.class)
	public ResponseEntity<ErroResposta> tratarNaoEncontrado
	(RecursoNaoEncontradoException ex, WebRequest requisicao){
		ErroResposta erro = new ErroResposta(Instant.now(), 404, "Recurso não "
				+ "encontrado", ex.getMessage(), caminho(requisicao), Map.of());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
	}	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErroResposta> trataValidacao
	(MethodArgumentNotValidException ex, WebRequest requisicao){
		Map<String, String> campos = new LinkedHashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(
				erro -> campos.putIfAbsent(erro.getField(), erro.getDefaultMessage()));
		ErroResposta resposta = new ErroResposta(Instant.now(), 400, 
				"Dados inválidos", "Verifique os campos informados", 
				caminho(requisicao), campos);
		return ResponseEntity.badRequest().body(resposta);
				}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErroResposta> tratarConflito(DataIntegrityViolationException ex, WebRequest requisicao) {
		ErroResposta erro = new ErroResposta(Instant.now(), 409, "Conflito de dados",
				"Já existe um time cadastrado com este CNPJ", caminho(requisicao), Map.of());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
	}
	
		
	/*
	 * Record interno que define o JSON padronizado dos erros da API	
	 */
	public record ErroResposta(Instant instante, int status, String erro, 
			String mensagem, String caminho, Map<String, String> campos) {
		
	}
		
	private String caminho(WebRequest requisicao) {
		return requisicao.getDescription(false).replace("uri=", "");
	}

}
