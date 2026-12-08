package br.edu.ifms.rest_time.dto;

import java.time.LocalDate;

import br.edu.ifms.rest_time.entity.Time;

public record TimeResposta(
		Long id,
		String razaoSocial,
		String nomeFantasia,
		String sigla,
		String cnpj,
		String tipoOrganizacao,
		LocalDate dataFundacao) {
	/*
	 * Converter uma entidade persistida em um objeto seguro para resposta.
	 */
	public static TimeResposta de(Time time) {
		return new TimeResposta(time.getId(), time.getRazaoSocial(), time.getNomeFantasia(), time.getSigla(),
				time.getCnpj(), time.getTipoOrganizacao(), time.getDataFundacao());
	}

}
