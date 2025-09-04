package br.com.etecia.epictask.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.etecia.epictask.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
