package com.Response.Entity;


import jakarta.persistence.*;

@Entity
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estoque")
    private Long idEstoque;
    
    @Column(name = "localizacao")
    private String localizacao;
    
    @Column(name = "quantidade")
    private Integer quantidade;
    
    @ManyToOne
    @JoinColumn(name = "idProduto", nullable = false)
    private Produtos produto;

    public Estoque() {}

    public Estoque(Long idEstoque, String localizacao, Integer quantidade, Produtos produto) {
        this.idEstoque = idEstoque;
        this.localizacao = localizacao;
        this.quantidade = quantidade;
        this.produto = produto;
    }

    // Getters e Setters
    public Long getIdEstoque() { return idEstoque; }
    public void setIdEstoque(Long idEstoque) { this.idEstoque = idEstoque; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public Produtos getProduto() { return produto; }
    public void setProduto(Produtos produto) { this.produto = produto; }
}