package com.Marcos.Gerenciador.de.pedidos.Aplicação;

import com.Marcos.Gerenciador.de.pedidos.Domain.CategoriaDomain;
import com.Marcos.Gerenciador.de.pedidos.Domain.PedidoDomain;
import com.Marcos.Gerenciador.de.pedidos.Domain.ProdutoDomain;
import com.Marcos.Gerenciador.de.pedidos.Repository.CategoriaRepository;
import com.Marcos.Gerenciador.de.pedidos.Repository.PedidoRepository;
import com.Marcos.Gerenciador.de.pedidos.Repository.ProdutoRepository;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);


    public void rodando(CategoriaRepository repositorioCate, PedidoRepository repositorioPedi, ProdutoRepository repositorioProdu){
        Boolean rodando = true;

        while(rodando){
            System.out.println("""
                *************Bem vindo ao Gerenciador dos pedidos🧾!!*************
                
                1 - Adicionar produto🛒
                2 - Adicionar pedido📦
                3 - Adicionar Categoria🏷️
                0 - Sair🚪 """);
            var resposta = sc.nextInt();
            sc.nextLine();

            switch (resposta){
                case 1:
                    System.out.print("Digite o nome do produto: ");
                    var nameProduct = sc.nextLine();

                    System.out.print("Digite o valor do produto: ");
                    var valorProduct = sc.nextDouble();

                    var product = new ProdutoDomain(nameProduct, valorProduct);

                    repositorioProdu.save(product);
                    break;

                case 2:
                    System.out.println("Digite a data em que o pedido foi feito!\n");
                    System.out.print("Dia: ");
                    var dayOrder = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Mês(ex: 11 = novembro e 02 = fevereiro): ");
                    var monthOrder = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Ano: ");
                    var yearOrder = sc.nextInt();
                    sc.nextLine();

                    LocalDate data = LocalDate.of(yearOrder, monthOrder, dayOrder);
                    var order = new PedidoDomain(data);

                    repositorioPedi.save(order);
                    break;

                case 3:
                    System.out.println("Digite o nome da categoria:");
                    String nameCategory = sc.nextLine();

                    var category = new CategoriaDomain(nameCategory);

                    repositorioCate.save(category);
                    break;

                case 0:
                    System.out.println("saindo...");
                    rodando = false;
                    break;

            }
        }

        System.out.println("Programa finalizado✅.");



    }
}
