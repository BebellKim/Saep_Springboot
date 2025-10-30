package com.Response.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Response.Entity.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
}