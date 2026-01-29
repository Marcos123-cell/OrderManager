package com.Marcos.Gerenciador.de.pedidos.Domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "pedidos")
public class PedidoDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_Pedido")
    private LocalDate data;

    public PedidoDomain(LocalDate data) {
        this.data = data;
    }

    public PedidoDomain() {
    }

    public Long getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }
}
