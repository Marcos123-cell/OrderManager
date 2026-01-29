package com.Marcos.Gerenciador.de.pedidos.Repository;

import com.Marcos.Gerenciador.de.pedidos.Domain.ProdutoDomain;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository< ProdutoDomain, Long > {
}
