/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.excecao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author 2830482511008
 */
public class Venda {

    public List<Produto> produtos = new ArrayList<>();
    public int quantidade;
    public float valorFinal;
    public Scanner scanner = new Scanner(System.in);

    public void vender() {
        String nomeProduto;
        exibirProdutos();

        System.out.println("Selecione um item para comprar");
        nomeProduto = scanner.nextLine();

        if (nomeProduto.toLowerCase().equals("cerveja") || nomeProduto.toLowerCase().equals("ayahuasca")) {
            try {
                venderBebida(nomeProduto);
            } catch (ForbiddenException e) {
                logExcpetion(e);
            }
        }

        if (nomeProduto.toLowerCase().toLowerCase().equals("morfina")) {
            venderRemedio(nomeProduto);
        }
        
        if (nomeProduto.toLowerCase().equals("chocolate") || nomeProduto.toLowerCase().equals("agua")) {
            adicionarValorFinal(nomeProduto);
        }
        
        System.out.println("\n\nQuantidade: " + quantidade);
        System.out.println("Valor total: " + valorFinal + "\n\n");
    }

    public void exibirProdutos() {
        System.out.println("Lista de produtos: ");
        produtos.forEach(produto -> {
            System.out.println(produto.getNome() + ": " + produto.getPreco() + " - " + produto.getTipoProduto());
        });
    }

    public void verificarIdade() throws ForbiddenException {
        System.out.println("Informe sua idade");

        int idade = scanner.nextInt();
        scanner.nextLine();

        if (idade < 18) {
            throw new ForbiddenException("Menores de idade não podem comprar esse produto");
        }
    }

    public void venderBebida(String nomeProduto) throws ForbiddenException {
        try {
            verificarIdade();

            if (nomeProduto.toLowerCase().equals("ayahuasca")) {
                System.out.println("Informe seu nome");
                String nome = scanner.nextLine();

                if (nome == null) {
                    throw new ForbiddenException("Nome não informado");
                }
            }

            adicionarValorFinal(nomeProduto);
        } catch (ForbiddenException e) {
            logExcpetion(e);
        }
    }

    public void venderRemedio(String nomeProduto) {
        try {
            verificarIdade();

            Receita receita = new Receita();

            System.out.println("Informe o número da receita");
            receita.setNumero(scanner.nextInt());
            scanner.nextLine();

            System.out.println("Informe a descrição da receita");
            receita.setDescricao(scanner.nextLine());

            adicionarValorFinal(nomeProduto);
        } catch (ForbiddenException e) {
            logExcpetion(e);
        }
    }

    public void adicionarValorFinal(String nomeProduto) {
        for (Produto produto : produtos) {
            if (nomeProduto.toLowerCase().equals(produto.getNome())) {
                this.valorFinal += produto.getPreco();
                this.quantidade += 1;
            }
        }
    }

    public void logExcpetion(Exception e, String message) {
        System.out.println("Ocorreu uma exceção do tipo: " + e.getClass().getName());
        System.out.println("Exceção: " + e.getMessage());
        System.out.println(message);
    }

    public void logExcpetion(Exception e) {
        System.out.println("Ocorreu uma exceção do tipo: " + e.getClass().getName());
        System.out.println("Exceção: " + e.getMessage());
    }
}
