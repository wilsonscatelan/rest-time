package br.edu.ifms.rest_time.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.edu.ifms.rest_time.dto.TimeEntrada;
import br.edu.ifms.rest_time.dto.TimeResposta;
import br.edu.ifms.rest_time.service.TimeService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/times")
public class TimeController {
	private final TimeService service;
	
	public TimeController (TimeService service) {
		this.service = service;
	}
	
	/*
	 * GET /api/times - retorna todos os times ou status 404.
	 */
	@GetMapping
	public List<TimeResposta> listar() {
		return service.listarTodos();
	}
	
	/*
	 * GET /api/times/1 - retorna um time ou o status 404.
	 */
	@GetMapping("/{id}")
	public TimeResposta buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	/*
	 * POST /api/times - válida o JSON, grava no banco e retorna
	 * o status 201 - Created
	 * O cabeçalho Locatio informa a URL do recurso que acabou de ser criado.
	 */
	@PostMapping
	public ResponseEntity<TimeResposta> cadastrar(@Valid @RequestBody TimeEntrada entrada) {
		TimeResposta salvo = service.cadastrar(entrada);
		URI localizacao = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(salvo.id()).toUri();
		return ResponseEntity.created(localizacao).body(salvo);
	}
	
	/*
	 * PUT - api/times/1 - substitui os dados e retorna status 200
	 */
	@PutMapping("/{id}")
	public TimeResposta atualizar(@PathVariable Long id, @Valid @RequestBody TimeEntrada entrada) {
		return service.atualizar(id, entrada);
	}

	/*
	 * DELETE - /api/times/1 - exclui e retorna 204 sem corpo
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.noContent().build();
	}
	
}
