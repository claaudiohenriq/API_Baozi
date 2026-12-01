package com.example.baoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.baoziStore.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
