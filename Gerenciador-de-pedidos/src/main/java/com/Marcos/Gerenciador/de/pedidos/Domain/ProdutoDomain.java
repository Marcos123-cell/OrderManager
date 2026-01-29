package com.Marcos.Gerenciador.de.pedidos.Domain;

import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class ProdutoDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, name = "nome")
    private String name;

    @Column(name = "valor")
    private Double preco;

    public ProdutoDomain(String name, Double preco) {
        this.name = name;
        this.preco = preco;
    }

    public ProdutoDomain() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPreco() {
        return preco;
    }
}
