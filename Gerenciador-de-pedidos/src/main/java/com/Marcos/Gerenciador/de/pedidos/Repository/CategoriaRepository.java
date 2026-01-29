package com.Marcos.Gerenciador.de.pedidos.Repository;

import com.Marcos.Gerenciador.de.pedidos.Domain.CategoriaDomain;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaDomain, Long> {
}
