package com.Marcos.Gerenciador.de.pedidos;

import com.Marcos.Gerenciador.de.pedidos.Aplicação.Main;
import com.Marcos.Gerenciador.de.pedidos.Repository.CategoriaRepository;
import com.Marcos.Gerenciador.de.pedidos.Repository.PedidoRepository;
import com.Marcos.Gerenciador.de.pedidos.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderManagerApplication implements CommandLineRunner {

    @Autowired
    CategoriaRepository cateRepo;

    @Autowired
    PedidoRepository pedidoRepo;

    @Autowired
    ProdutoRepository produRepo;

	public static void main(String[] args) {
		SpringApplication.run(OrderManagerApplication.class, args);


	}

    @Override
    public void run(String... args) throws Exception {
        var main = new Main();

        main.rodando(cateRepo, pedidoRepo, produRepo);

    }
}
