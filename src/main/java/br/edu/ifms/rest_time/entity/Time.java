package br.edu.ifms.rest_time.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="time")
public class Time {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 120)
	private String razaoSocial;
	
	@Column(nullable = false, length = 120)
	private String nomeFantasia;
	
	@Column(nullable = false, length = 5)
	private String sigla;
	
	@Column(nullable = false, unique = true, length = 14)
	private String cnpj;
	
	@Column(nullable = false, length = 20)
	private String tipoOrganizacao;
	
	@Column(nullable = false)
	private LocalDate dataFundacao;

	/*
	 * Construtor vazio obrigatório para JPA criar objetos.
	 */
	public Time () {
		
	}

	/*
	 * Construtor usado pela camada de serviço ao cadastrar um produto.
	 */
	public Time(String razaoSocial, String nomeFantasia, String sigla, String cnpj, String tipoOrganizacao,
			LocalDate dataFundacao) {
		super();
		this.razaoSocial = razaoSocial;
		this.nomeFantasia = nomeFantasia;
		this.sigla = sigla;
		this.cnpj = cnpj;
		this.tipoOrganizacao = tipoOrganizacao;
		this.dataFundacao = dataFundacao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}

	public String getNomeFantasia() {
		return nomeFantasia;
	}

	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getTipoOrganizacao() {
		return tipoOrganizacao;
	}

	public void setTipoOrganizacao(String tipoOrganizacao) {
		this.tipoOrganizacao = tipoOrganizacao;
	}

	public LocalDate getDataFundacao() {
		return dataFundacao;
	}

	public void setDataFundacao(LocalDate dataFundacao) {
		this.dataFundacao = dataFundacao;
	}
	
	
}
