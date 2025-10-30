package com.Response.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Response.Entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
}