package com.Response.Entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "produto")
public class Produtos {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "nome")
	private String nome;

	@Column(name = "descricao")
	private String descricao;

	@Column(name = "preco_custo")
	private Double precoCusto;

	@Column(name = "preco_venda")
	private Double precoVenda;

	@Column(name = "estoque_minimo")
	private Double estoqueMinimo;

	@Column(name = "marca")
	private String marca;

	@Column(name = "modelo")
	private String modelo;

	@Column(name = "ano_fabricacao")
	private String anoFabricacao;

	@Column(name = "compatibilidade")
	private String compatibilidade;

	public Produtos() {}

	public Produtos(Long id, String nome, String descricao, Double precoCusto, Double precoVenda, Double estoqueMinimo, String marca, String modelo, String anoFabricacao, String compatibilidade) {
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.precoCusto = precoCusto;
		this.precoVenda = precoVenda;
		this.estoqueMinimo = estoqueMinimo;
		this.marca = marca;
		this.modelo = modelo;
		this.anoFabricacao = anoFabricacao;
		this.compatibilidade = compatibilidade;
	}

	// Getters e Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }
	public String getDescricao() { return descricao; }
	public void setDescricao(String descricao) { this.descricao = descricao; }
	public Double getPrecoCusto() { return precoCusto; }
	public void setPrecoCusto(Double precoCusto) { this.precoCusto = precoCusto; }
	public Double getPrecoVenda() { return precoVenda; }
	public void setPrecoVenda(Double precoVenda) { this.precoVenda = precoVenda; }
	public Double getEstoqueMinimo() { return estoqueMinimo; }
	public void setEstoqueMinimo(Double estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }
	public String getMarca() { return marca; }
	public void setMarca(String marca) { this.marca = marca; }
	public String getModelo() { return modelo; }
	public void setModelo(String modelo) { this.modelo = modelo; }
	public String getAnoFabricacao() { return anoFabricacao; }
	public void setAnoFabricacao(String anoFabricacao) { this.anoFabricacao = anoFabricacao; }
	public String getCompatibilidade() { return compatibilidade; }
	public void setCompatibilidade(String compatibilidade) { this.compatibilidade = compatibilidade; }
}
