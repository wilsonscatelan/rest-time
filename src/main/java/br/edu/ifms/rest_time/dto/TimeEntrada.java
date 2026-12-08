package br.edu.ifms.rest_time.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) - recebido no POST e no PUT.
 * 
 * Separar o JSON de entrada da entidade impede que o cliente altere
 * campos que pertecem ao servidor, como ID e concentra aqui as regras
 * de validação dos campos da classe Time.
 */
public record TimeEntrada(
		@NotBlank(message = "É necessário informar Razão Social")
		@Size(max = 120, message = "Deve possuir no máximo 120 caracteres")
		String razaoSocial,
		
		@NotBlank(message = "É necessário informar o Nome Fantasia/Popular do clube")
		@Size(max = 120, message = "Deve possuir no máximo 120 caracteres")
		String nomeFantasia,
		
		@NotBlank(message = "Todo time deve possuir uma sigla para identificação")
		@Size(max = 5, message = "A sigla deve ser breve, não podendo exceder 5 caracteres")
		String sigla,
		
		@NotBlank(message = "Todo time ou organização deve possuir um CNPJ")
		@Size(max = 14, message = "O CNPJ não pode exceder 14 caracteres como padrão")
		String cnpj,
		
		@NotBlank(message = "Todo time tem seu tipo de organização especificado")
		String tipoOrganizacao,
		
		@NotNull(message = "É necessário informar a data de fundação")
		@PastOrPresent(message = "A data de fundação não pode ser futura")
		LocalDate dataFundacao) {

}
