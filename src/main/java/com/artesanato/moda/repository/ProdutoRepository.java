package com.artesanato.moda.repository;

import com.artesanato.moda.model.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    public List<Produto> findAllByNomeProdutoContainingIgnoreCase(String nomeProduto);
}