/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.excecao;

/**
 *
 * @author 2830482511008
 */
public class Excecao {

    public static void main(String[] args) {
        Venda venda = new Venda();
        
        Produto agua = new Produto("agua", 20.0f, "Bebida");
        Produto cerveja = new Produto("cerveja", 37.0f, "Bebida");
        Produto ayahuasca = new Produto("ayahuasca", 12.0f, "Bebida");
        Produto chocolate = new Produto("chocolate", 15.0f, "Comum");
        Produto morfina = new Produto("morfina", 12.0f, "Remédio");
        
        venda.produtos.add(agua);
        venda.produtos.add(cerveja);
        venda.produtos.add(ayahuasca);
        venda.produtos.add(chocolate);
        venda.produtos.add(morfina);
        
        while(true) {
            venda.vender();
        }
    }
}
