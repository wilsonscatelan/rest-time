package br.edu.ifms.rest_time.exception;
/*
 * Exceção lançada quando o id solicitado não existe no banco de dados
 */
public class RecursoNaoEncontradoException extends RuntimeException { 
	private static final long serialVersionUID = 1l;
	
	public RecursoNaoEncontradoException(String mensagem) {
		super(mensagem);
	}

}
