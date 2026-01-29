package com.Marcos.Gerenciador.de.pedidos.Repository;

import com.Marcos.Gerenciador.de.pedidos.Domain.PedidoDomain;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository< PedidoDomain, Long > {
}
