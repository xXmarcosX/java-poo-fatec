/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.excecao;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * classe criada para demonstrar tratamento de exceção
 *
 * @author marcos
 */
public class Divisao {

    float a, b, div;

    public void realizarDivisao() {
        try {
            a = Float.parseFloat(JOptionPane.showInputDialog("Digite o primeiro número"));
            b = Float.parseFloat(JOptionPane.showInputDialog("Digite o segundo número"));

            div = realizarDivisao(a, b);

            System.out.println("Resultado: " + div);

        } catch (ArithmeticException e) {
            logExcpetion(e, "Não existe divisão por zero");
        } catch (NumberFormatException e) {
            logExcpetion(e, "Insira apenas números");
        } catch (DivisaoException e) {
            logExcpetion(e);
        } catch (Exception e) {
            logExcpetion(e, "Erro desconhecido");
        }
    }

    public float realizarDivisao(float a, float b) throws DivisaoException {
        if (b > a) {
            throw new DivisaoException("O segundo número não pode ser maior que o primeiro");
        }
        if (a > 100) {
            throw new DivisaoException("O primeiro número não pode ser maior que 100");
        }
        if (a < 0 || b < 0) {
            throw new DivisaoException("Os números não podem ser negativos");
        }

        return (float) a / b;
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
