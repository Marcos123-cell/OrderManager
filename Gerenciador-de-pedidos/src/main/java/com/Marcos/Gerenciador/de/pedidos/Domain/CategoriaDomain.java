package com.Marcos.Gerenciador.de.pedidos.Domain;

import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class CategoriaDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String name;

    public CategoriaDomain(String name) {
        this.name = name;
    }

    public CategoriaDomain() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
