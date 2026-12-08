package br.edu.ifms.rest_time.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifms.rest_time.dto.TimeEntrada;
import br.edu.ifms.rest_time.dto.TimeResposta;
import br.edu.ifms.rest_time.entity.Time;
import br.edu.ifms.rest_time.exception.RecursoNaoEncontradoException;
import br.edu.ifms.rest_time.repository.TimeRepository;

@Service
public class TimeService {

	private final TimeRepository repository;
	
	/**
	 * injeção de dependência por construtor, forma recomendada pelo Spring.
	 */
	public TimeService(TimeRepository repository) {
		this.repository = repository;
	}
	
	@Transactional(readOnly = true)
	public List<TimeResposta> listarTodos() {
		return repository.findAll().stream().map(TimeResposta::de).toList();
	}
	
	@Transactional(readOnly = true)
	public TimeResposta buscarPorId(Long id) {
		return TimeResposta.de(LocalizarEntidade(id));
	}
	
	private Time LocalizarEntidade(Long id) {
		return repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Time não encontrado com o id" + id));
	}
	
	public TimeResposta cadastrar(TimeEntrada entrada) {
		Time novoTime = new Time(
				entrada.razaoSocial().trim(),
				entrada.nomeFantasia().trim(),
				entrada.sigla().trim(),
				entrada.cnpj().trim(),
				entrada.tipoOrganizacao().trim(),
				entrada.dataFundacao()
				);
		
		return TimeResposta.de(repository.save(novoTime));
		
	}
	
	@Transactional
	public TimeResposta atualizar(Long id, TimeEntrada entrada) {
		Time time = LocalizarEntidade(id);
		time.setRazaoSocial(entrada.razaoSocial().trim());
		time.setNomeFantasia(entrada.nomeFantasia().trim());
		time.setSigla(entrada.sigla().trim());
		time.setCnpj(entrada.cnpj().trim());
		time.setTipoOrganizacao(entrada.tipoOrganizacao().trim());
		time.setDataFundacao(entrada.dataFundacao());
		return TimeResposta.de(time);
	}
	
	public void excluir(Long id) {
		Time time = LocalizarEntidade(id);
		repository.delete(time);
	}
	
	
}
