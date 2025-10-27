package com.generation.goal02_farmacia.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.goal02_farmacia.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
	public List<Produto> findAllByTituloContainingIgnoreCase(String titulo); //Query Methods
	public List<Produto> findAllByPrecoGreaterThanOrderByPrecoDesc(BigDecimal preco); //Query Methods: filtra GREATER (MAIOR) que x valor, e ordena em decrescente
	public List<Produto> findAllByPrecoLessThanEqualOrderByPrecoAsc(BigDecimal preco); //Query Methods: filtra LESS (MENOR) que x valor, e ordena em crescente
	public List<Produto> findAllByPrecoBetween(BigDecimal min, BigDecimal max); //Query Methods: filtra valores BETWEEN (entre) x e y


}
